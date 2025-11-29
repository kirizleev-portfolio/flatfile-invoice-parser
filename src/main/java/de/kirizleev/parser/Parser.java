package de.kirizleev.parser;

import de.kirizleev.parser.model.*;
import de.kirizleev.parser.output.OutputGenerator;
import de.kirizleev.parser.validation.*;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;


/**
 * The parser reads a flat file with HEAD/TEXT/ALC/POS records,
 * validates each line and builds a structured object hierarchy (HeadBlock/PosBlock).
 * Afterwards, a JSON file is generated for each HEAD.
 */

public class Parser {
    // The current POS block so that following TEXT/ALC records on the POS level can be mapped to it
    private PosBlock posBlock = null;

    // All HEAD blocks in the file (for validation and JSON output)
    private List<HeadBlock> headBlocks = new ArrayList<>();

    // Remembers whether we are currently on the HEAD or POS level
    private BlockState currentBlock = BlockState.NONE;

    // The most recently read HEAD block; TEXT/ALC records are mapped to this block
    private HeadBlock headBlock;

    private static final Logger LOG = Logger.getLogger(Parser.class.getName());


    public static void main(String[] args) {
        // Expects exactly one parameter: the file path
        if (args.length != 1) {
            System.err.println("Enter as an argument only the file path");
            System.exit(1);
        }

        String inputFilename = args[0];

        try {
            Parser parser = new Parser();
            parser.readFile(inputFilename);

            // Checks the data according to the documentation (occurrences, VAT consistency)
            MWSValidator mwsValidator = new MWSValidator();
            List<HeadBlock> validHeadBlocks = new ArrayList<>();

            for (HeadBlock headBlock : parser.headBlocks){
                boolean occurenceOk = parser.checkOccurence(headBlock);
                boolean mwsOk = mwsValidator.checkTaxRatesConsistency(headBlock);

                if (!occurenceOk) {
                    LOG.warning("HEAD OHTDON " + headBlock.getHead().getOhtdon()
                            + " has failed the occurence check – HEAD will be skipped.");
                    continue;
                }
                if (!mwsOk) {
                    LOG.warning("HEAD OHTDON " + headBlock.getHead().getOhtdon()
                            + " has inconsistent VAT configuration – HEAD will be skipped.");
                    continue;
                }

                validHeadBlocks.add(headBlock);
            }

            // Creats for each head block a JSON file
            OutputGenerator outputGenerator = new OutputGenerator(validHeadBlocks);
            outputGenerator.generateOutput(inputFilename);

        } catch (IOException e) {
            LOG.severe("There was an error, while accessing input file '" + inputFilename + "': " + e.getMessage());
            System.exit(1);
        } catch (IllegalArgumentException e) {
            LOG.severe("The source structure seems to be invalid: " + e.getMessage());
            System.exit(1);
        }
    }

    public void readFile(String filename) throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            int lineNumber = 0;

            while ((line = reader.readLine()) != null) {
                lineNumber++;
                if (containsIllegalControlChars(line)){
                    LOG.warning("Line " + lineNumber +
                            ": Control characters except the record delimiter at the end of the line are not allowed");
                    continue;
                }

                String[] fields = line.split("\\|", -1);

                // fields[0] is the record type (HEAD, TEXT, ALC, POS)
                switch (fields[0]) {
                    case "HEAD":
                        handleHead(fields, lineNumber);
                        break;
                    case "TEXT":
                        handleText(fields, lineNumber);
                        break;
                    case "ALC":
                        handleAlc(fields, lineNumber);
                        break;
                    case "POS":
                        handlePos(fields, lineNumber);
                        break;
                    default:
                        LOG.warning("Unknown record type '" + fields[0] +
                                "' in line " + lineNumber + " – RecordType cannot be something else than HEAD, TEXT, ALC, POS.");
                }
            }
        }
    }

    // Flatfile rules: control characters except the record delimiter at the end of the line are not allowed

    private boolean containsIllegalControlChars(String line) {
        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);

            if (c < 32 || c == 127) {
                return true;
            }
        }
        return false;
    }

    private void handleHead(String[] fields, int lineNumber){
        HeadValidator headValidator = new HeadValidator(fields, lineNumber);
        Head head = headValidator.validate();

        if (head == null) {
            headBlock = null;
            currentBlock = BlockState.SKIP_HEAD;
            return;
        }

        headBlock = new HeadBlock(head);
        headBlocks.add(headBlock);
        currentBlock = BlockState.HEAD;
    }

    private void handleText(String[] fields, int lineNumber) {
        TextValidator textValidator = new TextValidator(fields, lineNumber);
        Text text = textValidator.validate();

        if (text == null) {
            LOG.warning("Line " + lineNumber +
                    ": TEXT record has validation errors – TEXT will be skipped.");
            return;
        }

        // TEXT records must be mapped to the current block, either the HEAD or the POS
        if (currentBlock == BlockState.HEAD) {
            headBlock.addToTextsOfHead(text);
        } else if (currentBlock == BlockState.POS) {
            posBlock.addToTextsOfPos(text);
        } else if (currentBlock == BlockState.SKIP_HEAD) {
            LOG.warning("Line " + lineNumber +
                    ": The record is going to be skipped due to invalid previous HEAD record");
        } else if (currentBlock == BlockState.SKIP_POS) {
            LOG.warning("Line " + lineNumber +
                    ": The record is going to be skipped due to invalid previous POS record");
        } else {
            throw new IllegalArgumentException("Variable currentBlock was not initialized");
        }
    }

    private void handleAlc(String[] fields, int lineNumber) {
        AlcValidator alcValidator = new AlcValidator(fields, lineNumber);
        Alc alc = alcValidator.validate();

        if (alc == null) {
            LOG.warning("Line " + lineNumber +
                    ": ALC record has validation errors – ALC will be skipped.");
            return;
        }

        // ALC records must be mapped to the current block, either the HEAD or the POS
        if (currentBlock == BlockState.HEAD) {
            headBlock.addToAlcsOfHead(alc);
        } else if (currentBlock == BlockState.POS) {
            posBlock.addToAlcsOfPos(alc);
        } else if (currentBlock == BlockState.SKIP_HEAD) {
            LOG.warning("Line " + lineNumber +
                    ": The record is going to be skipped due to invalid previous HEAD record");
        } else if (currentBlock == BlockState.SKIP_POS) {
            LOG.warning("Line " + lineNumber +
                    ": The record is going to be skipped due to invalid previous POS record");
        } else {
            throw new IllegalArgumentException("Variable currentBlock was not initialized");
        }
    }

    private void handlePos(String[] fields, int lineNumber) {
        PosValidator posValidator = new PosValidator(fields, lineNumber);
        Pos pos = posValidator.validate();

        // Rule from the documentation: a POS line without a previous HEAD line is not allowed
        if (headBlock == null) {
            LOG.warning("Line " + lineNumber +
                    ": POS without HEAD before is not allowed - POS will be skipped.");
            return;
        }

        if (currentBlock == BlockState.SKIP_HEAD) {
            LOG.warning("Line " + lineNumber +
                    ": The record is going to be skipped due to invalid previous HEAD record");
            return;
        }

        if (pos == null) {
            LOG.warning("Line " + lineNumber +
                    ": POS record has validation errors – POS will be skipped.");
            currentBlock = BlockState.SKIP_POS;
            return;
        }

        posBlock = new PosBlock(pos);
        headBlock.addToPosBlocksOfHead(posBlock);
        currentBlock = BlockState.POS;
    }


    private boolean checkOccurence(HeadBlock headBlock) {
        // checkHeadLimits procedure checks the limits for TEXT/ALC/POS per HEAD
        // checkPosLimits procedure checks the limits for TEXT/ALC per POS

        return checkHeadLimits(headBlock) && checkPosLimits(headBlock);
    }

    private boolean checkHeadLimits(HeadBlock headBlock){
        boolean checkHeadLimits = true;

        if (headBlock.getSizeTextsOfHead() > 9999) {
            LOG.warning("There are more TEXTs of HEAD than 9999 for the HEAD OHTDON: " + headBlock.getHead().getOhtdon());
            checkHeadLimits = false;
        }
        if (headBlock.getSizeAlcsOfHead() > 99){
            LOG.warning("There are more ALCs of HEAD than 99 for the HEAD OHTDON: " + headBlock.getHead().getOhtdon());
            checkHeadLimits = false;
        }
        if (headBlock.getSizePosBlocksOfHead() > 999999){
            LOG.warning("There are more POSes of HEAD than 999999 for the HEAD OHTDON: " + headBlock.getHead().getOhtdon());
            checkHeadLimits = false;
        }
        if (headBlock.getSizePosBlocksOfHead() < 1) {
            LOG.warning("There are no POSes of HEAD (OHTDON: " + headBlock.getHead().getOhtdon() + ")");
            checkHeadLimits = false;
        }

        return checkHeadLimits;
    }
    private boolean checkPosLimits(HeadBlock headBlock){
        boolean ok = true;

        boolean areTextsOfPosOverLimit = headBlock.getPosBlocksOfHead().
                stream().
                anyMatch(pb -> pb.getSizeOfTextsOfPos() > 9999);
        if (areTextsOfPosOverLimit){
            LOG.warning("There are more TEXTs of POS than 9999 for the HEAD OHTDON: " + headBlock.getHead().getOhtdon());
            ok = false;
        }
        boolean areAlcsOfPosOverLimit = headBlock.getPosBlocksOfHead().
                stream().
                anyMatch(pb -> pb.getSizeOfAlcsOfPos() > 99);
        if (areAlcsOfPosOverLimit){
            LOG.warning("There are more ALCs of POS than 99 for the HEAD OHTDON: " + headBlock.getHead().getOhtdon());
            ok = false;
        }

        return ok;
    }
}