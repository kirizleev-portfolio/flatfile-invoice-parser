package de.kirizleev.parser.output;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import de.kirizleev.parser.model.HeadBlock;

import java.io.File;
import java.io.IOException;
import java.util.List;

public class OutputGenerator {
    private final List<HeadBlock> headBlocks;

    public OutputGenerator(List<HeadBlock> headBlocks) {
        this.headBlocks = headBlocks;
    }

    public void generateOutput(String inputFilename) throws IOException {
        ObjectMapper mapper = new ObjectMapper()
                .registerModule(new JavaTimeModule())
                .disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

        for(HeadBlock headBlock : headBlocks){
            // For each HEAD one output file is generated:
            // The file name according to the documentation: <input file name> + "_" + <OHTDON> + ".json"
            String outputFileName = inputFilename + "_" + headBlock.getHead().getOhtdon() + ".json";
            mapper.writerWithDefaultPrettyPrinter().writeValue(new File(outputFileName), headBlock);
        }
    }

    public List<HeadBlock> getHeadBlocks() {
        return headBlocks;
    }

}
