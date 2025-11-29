package de.kirizleev.parser.validation;

import de.kirizleev.parser.AbstractValidator;
import de.kirizleev.parser.model.Head;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.math.BigDecimal;


/**
 * Checks all constraints for HEAD records from the specification and
 * maps a valid flatfile line into a Head object.
 */

public class HeadValidator extends AbstractValidator {
    private Head head;

    public HeadValidator(String[] fields, int lineNumber) {
        super(fields, lineNumber);
    }

    /**
     * Executes all validation steps in the defined order
     * and returns a fully mapped Head object.
     * <p>
     * throws IllegalArgumentException if any HEAD field violates the specification
     */

    public Head validate() {
        validateRequiredFields();
        validateLengthOfFields();
        validateFormats();
        validateOptionalFields();
        return mapFieldsToRecord();
    }

    private void validateRequiredFields() {
        if (fields[1].isEmpty()) {
            markInvalid("OHTRCP required");
        }
        if (fields[2].isEmpty()) {
            markInvalid("OHTSND required");
        }
        if (fields[3].isEmpty()) {
            markInvalid("OHTDOT required");
        }
        if (fields[4].isEmpty()) {
            markInvalid("OHTDOD required");
        }
        if (fields[5].isEmpty()) {
            markInvalid("OHTDON required");
        }
        if (fields[6].isEmpty()) {
            markInvalid("OHTNRF required");
        }
        if (fields[7].isEmpty()) {
            markInvalid("OHTDLD required");
        }
        if (fields[8].isEmpty()) {
            markInvalid("OHTON required");
        }
        if (fields[9].isEmpty()) {
            markInvalid("OHTOND required");
        }
        if (fields[10].isEmpty()) {
            markInvalid("OHTDQ required");
        }
        if (fields[15].isEmpty()) {
            markInvalid("OHTIBY required");
        }
        if (fields[16].isEmpty()) {
            markInvalid("OHTVABY required");
        }
        if (fields[17].isEmpty()) {
            markInvalid("OHTIIV required");
        }
        if (fields[18].isEmpty()) {
            markInvalid("OHTVAIV required");
        }
        if (fields[19].isEmpty()) {
            markInvalid("OHTIDP required");
        }
        if (fields[32].isEmpty()) {
            markInvalid("OHTISU required");
        }
        if (fields[33].isEmpty()) {
            markInvalid("OHTRSU required");
        }
        if (fields[34].isEmpty()) {
            markInvalid("OHTVASU required");
        }
        if (fields[35].isEmpty()) {
            markInvalid("OHTIPE required");
        }
        if (fields[36].isEmpty()) {
            markInvalid("OHTVAPE required");
        }
        if (fields[37].isEmpty()) {
            markInvalid("OHTIPR required");
        }
        if (fields[39].isEmpty()) {
            markInvalid("OHTRFW required");
        }
        if (fields[40].isEmpty()) {
            markInvalid("OHTFOA required");
        }
        if (fields[41].isEmpty()) {
            markInvalid("OHTGES required");
        }
        if (fields[42].isEmpty()) {
            markInvalid("OHTZAB required");
        }
        if (fields[43].isEmpty()) {
            markInvalid("OHTGPB required");
        }
        if (fields[44].isEmpty()) {
            markInvalid("OHTSPB required");
        }
        if (fields[45].isEmpty()) {
            markInvalid("OHTGSB required");
        }
        if (fields[46].isEmpty()) {
            markInvalid("OHTINVTYP required");
        }

    }

    private void validateLengthOfFields() {
        if (fields[0].length() != 4) {
            markInvalid("RECID is not 4 symbols long");
        }
        if (fields[1].length() > 35) {
            markInvalid("OHTRCP is too long");
        }
        if (fields[2].length() > 35) {
            markInvalid("OHTSND is too long");
        }
        if (fields[3].length() > 3) {
            markInvalid("OHTDOT is too long");
        }
        if (fields[4].length() != 10) {
            markInvalid("OHTDOD length is not 10 symbols");
        }
        if (fields[5].length() > 35) {
            markInvalid("OHTDON is too long");
        }
        if (fields[6].length() != 1) {
            markInvalid("OHTNRF contains more than one symbol");
        }
        if (fields[7].length() != 10) {
            markInvalid("OHTDLD length is not 10 symbols");
        }
        if (fields[8].length() > 35) {
            markInvalid("OHTON is too long");
        }
        if (fields[9].length() != 10) {
            markInvalid("OHTOND length is not 10 symbols");
        }
        if (fields[10].length() > 35) {
            markInvalid("OHTDQ is too long");
        }
        if (fields[15].length() > 13) {
            markInvalid("OHTIBY is too long");
        }
        if (fields[16].length() > 35) {
            markInvalid("OHTVABY is too long");
        }
        if (fields[17].length() > 13) {
            markInvalid("OHTIIV is too long");
        }
        if (fields[18].length() > 35) {
            markInvalid("OHTVAIV is too long");
        }
        if (fields[19].length() > 13) {
            markInvalid("OHTIDP is too long");
        }
        if (fields[32].length() > 13) {
            markInvalid("OHTISU is too long");
        }
        if (fields[33].length() > 35) {
            markInvalid("OHTRSU is too long");
        }
        if (fields[34].length() > 35) {
            markInvalid("OHTVASU is too long");
        }
        if (fields[35].length() > 13) {
            markInvalid("OHTIPE is too long");
        }
        if (fields[36].length() > 35) {
            markInvalid("OHTVAPE is too long");
        }
        if (fields[37].length() > 13) {
            markInvalid("OHTIPR is too long");
        }
        if (fields[39].length() > 4) {
            markInvalid("OHTRFW is too long");
        }
        if (fields[40].length() != 10) {
            markInvalid("OHTFOA length is not 10 symbols");
        }
        if (fields[41].length() > 15 || fields[41].length() < 4) {
            markInvalid("OHTGES length is longer than 15 symbols or less than 4 symbols");
        }
        if (fields[42].length() > 15 || fields[42].length() < 4) {
            markInvalid("OHTZAB length is longer than 15 symbols or less than 4 symbols");
        }
        if (fields[43].length() > 15 || fields[43].length() < 4) {
            markInvalid("OHTGPB length is longer than 15 symbols or less than 4 symbols");
        }
        if (fields[44].length() > 15 || fields[44].length() < 4) {
            markInvalid("OHTSPB length is longer than 15 symbols or less than 4 symbols");
        }
        if (fields[45].length() > 15 || fields[45].length() < 4) {
            markInvalid("OHTGSB length is longer than 15 symbols or less than 4 symbols");
        }
        if (fields[46].length() > 1) {
            markInvalid("OHTINVTYP is too long");
        }
    }

    private void validateFormats() {
        validateDate(fields[4], "OHTDOD");
        validateDate(fields[7], "OHTDLD");
        validateDate(fields[9], "OHTOND");
        validateCurrency(fields[39], "OHTRFW");
        validateDate(fields[40], "OHTFOA");
        validateBigDecimal(fields[41], "OHTGES");
        validateBigDecimal(fields[42], "OHTZAB");
        validateBigDecimal(fields[43], "OHTGPB");
        validateBigDecimal(fields[44], "OHTSPB");
        validateBigDecimal(fields[45], "OHTGSB");
    }

    private void validateOptionalFields() {
        if (!fields[11].isEmpty()) {
            if (fields[11].length() != 10) {
                markInvalid("OHTDQD length is not 10 symbols");
            }
            validateDate(fields[11], "OHTDQD");
        }
        if (!fields[12].isEmpty()) {
            if (fields[12].length() > 35) {
                markInvalid("OHTAKN is too long");
            }
        }
        if (!fields[13].isEmpty()) {
            if (fields[13].length() > 35) {
                markInvalid("OHTUSB is too long");
            }
        }
        if (!fields[14].isEmpty()) {
            if (fields[14].length() != 10) {
                markInvalid("OHTUSBD length is not 10 symbols");
            }
            validateDate(fields[14], "OHTUSBD");
        }
        if (!fields[20].isEmpty()) {
            if (fields[20].length() > 35) {
                markInvalid("OHTLN1 is too long");
            }
        }
        if (!fields[21].isEmpty()) {
            if (fields[21].length() > 35) {
                markInvalid("OHTLN2 is too long");
            }
        }
        if (!fields[22].isEmpty()) {
            if (fields[22].length() > 35) {
                markInvalid("OHTLN3 is too long");
            }
        }
        if (!fields[23].isEmpty()) {
            if (fields[23].length() > 35) {
                markInvalid("OHTLN4 is too long");
            }
        }
        if (!fields[24].isEmpty()) {
            if (fields[24].length() > 35) {
                markInvalid("OHTLN5 is too long");
            }
        }
        if (!fields[25].isEmpty()) {
            if (fields[25].length() > 35) {
                markInvalid("OHTLS1 is too long");
            }
        }
        if (!fields[26].isEmpty()) {
            if (fields[26].length() > 35) {
                markInvalid("OHTLS2 is too long");
            }
        }
        if (!fields[27].isEmpty()) {
            if (fields[27].length() > 35) {
                markInvalid("OHTLS3 is too long");
            }
        }
        if (!fields[28].isEmpty()) {
            if (fields[28].length() > 35) {
                markInvalid("OHTLS4 is too long");
            }
        }
        if (!fields[29].isEmpty()) {
            if (fields[29].length() > 35) {
                markInvalid("OHTLOR is too long");
            }
        }
        if (!fields[30].isEmpty()) {
            if (fields[30].length() > 9) {
                markInvalid("OHTLPL is too long");
            }
        }
        if (!fields[31].isEmpty()) {
            if (fields[31].length() > 3 || fields[31].length() < 2) {
                markInvalid("OHTLLA length is longer than 3 symbols or less than 2 symbols");
            }
        }
        if (!fields[38].isEmpty()) {
            if (fields[38].length() > 5 || fields[38].length() < 4) {
                markInvalid("OHTMWS length is longer than 5 symbols or less than 4 symbols");
            }
            validateBigDecimal(fields[38], "OHTMWS");
        }
        if (fields.length == 48) {
            if (!fields[47].isEmpty()) {
                if (fields[47].length() > 255) {
                    markInvalid("OHTPDF is too long");
                }
            }
        }


    }

    /**
     * Maps the validated flatfile fields into a Head object.
     * Dates use pattern yyyy-MM-dd, decimals use comma as separator.
     */

    private Head mapFieldsToRecord() {
        if (!isValid()) {
            return null;
        }

        head = new Head();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        head.setRecid(fields[0]);
        head.setOhtrcp(fields[1]);
        head.setOhtsnd(fields[2]);
        head.setOhtdot(fields[3]);
        head.setOhtdod(LocalDate.parse(fields[4], formatter));
        head.setOhtdon(fields[5]);
        head.setOhtnrf(fields[6].charAt(0));
        head.setOhtdld(LocalDate.parse(fields[7], formatter));
        head.setOhton(fields[8]);
        head.setOhtond(LocalDate.parse(fields[9], formatter));
        head.setOhtdq(fields[10]);
        head.setOhtiby(fields[15]);
        head.setOhtvaby(fields[16]);
        head.setOhtiiv(fields[17]);
        head.setOhtvaiv(fields[18]);
        head.setOhtidp(fields[19]);
        head.setOhtisu(fields[32]);
        head.setOhtrsu(fields[33]);
        head.setOhtvasu(fields[34]);
        head.setOhtipe(fields[35]);
        head.setOhtvape(fields[36]);
        head.setOhtipr(fields[37]);
        head.setOhtrfw(fields[39]);
        head.setOhtfoa(LocalDate.parse(fields[40], formatter));
        head.setOhtges(new BigDecimal(fields[41].replace(",", ".")));
        head.setOhtzab(new BigDecimal(fields[42].replace(",", ".")));
        head.setOhtgpb(new BigDecimal(fields[43].replace(",", ".")));
        head.setOhtspb(new BigDecimal(fields[44].replace(",", ".")));
        head.setOhtgsb(new BigDecimal(fields[45].replace(",", ".")));
        head.setOhtinvtyp(fields[46].charAt(0));

        head.setOhtdqd(fields[11].isEmpty() ? null : LocalDate.parse(fields[11], formatter));
        head.setOhtakn(fields[12].isEmpty() ? null : fields[12]);
        head.setOhtusb(fields[13].isEmpty() ? null : fields[13]);
        head.setOhtusbd(fields[14].isEmpty() ? null : LocalDate.parse(fields[14], formatter));
        head.setOhtln1(fields[20].isEmpty() ? null : fields[20]);
        head.setOhtln2(fields[21].isEmpty() ? null : fields[21]);
        head.setOhtln3(fields[22].isEmpty() ? null : fields[22]);
        head.setOhtln4(fields[23].isEmpty() ? null : fields[23]);
        head.setOhtln5(fields[24].isEmpty() ? null : fields[24]);
        head.setOhtls1(fields[25].isEmpty() ? null : fields[25]);
        head.setOhtls2(fields[26].isEmpty() ? null : fields[26]);
        head.setOhtls3(fields[27].isEmpty() ? null : fields[27]);
        head.setOhtls4(fields[28].isEmpty() ? null : fields[28]);
        head.setOhtlor(fields[29].isEmpty() ? null : fields[29]);
        head.setOhtlpl(fields[30].isEmpty() ? null : fields[30]);
        head.setOhtlla(fields[31].isEmpty() ? null : fields[31]);
        head.setOhtmws(fields[38].isEmpty() ? null : new BigDecimal(fields[38].replace(",", ".")));
        head.setOhtpdf(fields.length == 48 && !fields[47].isEmpty() ? fields[47] : null);

        return head;
    }

}
