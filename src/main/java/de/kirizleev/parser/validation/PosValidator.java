package de.kirizleev.parser.validation;

import de.kirizleev.parser.AbstractValidator;
import de.kirizleev.parser.model.Pos;

import java.math.BigDecimal;

/**
 * Applies all constraints for POS records from the specification
 * and maps a valid flatfile line into a Pos object.
 */

public class PosValidator extends AbstractValidator {

    public PosValidator(String[] fields, int lineNumber) {
        super(fields, lineNumber);
    }

    /**
     * Runs all validation steps in the defined order and returns
     * a fully mapped Pos object.
     * <p>
     * throws IllegalArgumentException if any POS field violates the specification
     */

    public Pos validate() {
        validateRequiredFields();
        validateLengthOfFields();
        validateSpecialFields();
        validateFormats();
        validateOptionalFields();
        if (fields.length > 16) markInvalid("There are more fields than expected");
        return mapFieldsToRecord();
    }

    private void validateRequiredFields() {
        if (fields[1].isEmpty()) {
            markInvalid("OPOLDF required");
        }
        if (fields[2].isEmpty()) {
            markInvalid("OPOEAN required");
        }
        if (fields[3].isEmpty()) {
            markInvalid("OPOSA required");
        }
        if (fields[4].isEmpty()) {
            markInvalid("OPOZTN required");
        }
        if (fields[5].isEmpty()) {
            markInvalid("OPOALT required");
        }
        if (fields[10].isEmpty()) {
            markInvalid("OPOPOB required");
        }
        if (fields[12].isEmpty()) {
            markInvalid("OPOEIP required");
        }
        if (fields[13].isEmpty()) {
            markInvalid("OPOEIPE required");
        }
        if (fields[14].isEmpty()) {
            markInvalid("OPOEIPB required");
        }
    }

    private void validateLengthOfFields() {
        if (fields[0].length() != 3) {
            markInvalid("RECID is not 3 symbols long");
        }
        if (fields[1].length() > 6) {
            markInvalid("OPOLDF is too long");
        }
        if (fields[2].length() > 13) {
            markInvalid("OPOEAN is too long");
        }
        if (fields[3].length() > 35) {
            markInvalid("OPOSA is too long");
        }
        if (fields[4].length() > 35) {
            markInvalid("OPOZTN is too long");
        }
        if (fields[5].length() > 35) {
            markInvalid("OPOALT is too long");
        }
        if (fields[10].length() > 15 || fields[10].length() < 4) {
            markInvalid("OPOPOB length is longer than 15 symbols or less than 4 symbols");
        }
        if (fields[12].length() > 15 || fields[12].length() < 4) {
            markInvalid("OPOEIP length is longer than 15 symbols or less than 4 symbols");
        }
        if (fields[13].length() != 3) {
            markInvalid("OPOEIPE is not 3 symbols long");
        }
        if (fields[14].length() > 10) {
            markInvalid("OPOEIPB is too long");
        }
    }

    private void validateFormats() {
        validateInt(fields[1], "OPOLDF");
        validateBigDecimal(fields[10], "OPOPOB");
        validateBigDecimal(fields[12], "OPOEIP");
        validateBigDecimal(fields[14], "OPOEIPB");
    }

    private void validateOptionalFields() {
        if (!fields[11].isEmpty()) {
            if (fields[11].length() > 15 || fields[11].length() < 4) {
                markInvalid("OPOGZA length is longer than 15 symbols or less than 4 symbols");
            }
            validateBigDecimal(fields[11], "OPOGZA");
        }
        if (!fields[15].isEmpty()) {
            if (fields[15].length() > 5 || fields[15].length() < 4) {
                markInvalid("OPOMWS length is longer than 5 symbols or less than 4 symbols");
            }
            validateBigDecimal(fields[15], "OPOMWS");
        }


    }

    /**
     * Validates special business rules:
     * - either OPOBEM or OPOMOB must be present
     * - if amount > 0 then the currency field is required
     */

    private void validateSpecialFields() {
        if (fields[6].isEmpty() && fields[8].isEmpty()) {
            markInvalid("OPOBEM or OPOMOB required");
        }
        if (!fields[6].isEmpty()) {
            if (fields[6].length() > 15 || fields[6].length() < 4) {
                markInvalid("OPOBEM length is longer than 15 symbols or less than 4 symbols");
            }
            validateBigDecimal(fields[6], "OPOBEM");
        }
        if (!fields[8].isEmpty()) {
            if (fields[8].length() > 15 || fields[8].length() < 4) {
                markInvalid("OPOMOB length is longer than 15 symbols or less than 4 symbols");
            }
            validateBigDecimal(fields[8], "OPOMOB");
        }
        if (!fields[6].isEmpty() && isValid()) {
            BigDecimal opobem = new BigDecimal(fields[6].replace(",", "."));
            if (opobem.compareTo(BigDecimal.ZERO) > 0) {
                if (fields[7].isEmpty()) {
                    markInvalid("OPOBEM is more than 0. OPOBEE required");
                } else {
                    if (fields[7].length() != 3) {
                        markInvalid("OPOBEE length is not 3 symbols");
                    }
                }
            }
        }
        if (!fields[8].isEmpty() && isValid()) {
            BigDecimal opomob = new BigDecimal(fields[8].replace(",", "."));
            if (opomob.compareTo(BigDecimal.ZERO) > 0) {
                if (fields[9].isEmpty()) {
                    markInvalid("OPOMOB is more than 0. OPOMOE required");
                } else {
                    if (fields[9].length() != 3) {
                        markInvalid("OPOMOE length is not 3 symbols");
                    }
                }

            }
        }
    }

    /**
     * Maps the validated flatfile fields into a Pos object.
     * Decimals use comma as input separator and are converted to BigDecimal.
     */

    private Pos mapFieldsToRecord() {
        if (!isValid()) {
            return null;
        }

        Pos pos = new Pos();

        pos.setRecid(fields[0]);
        pos.setOpoldf(Integer.parseInt(fields[1]));
        pos.setOpoean(fields[2]);
        pos.setOposa(fields[3]);
        pos.setOpoztn(fields[4]);
        pos.setOpoalt(fields[5]);
        pos.setOpopob(new BigDecimal(fields[10].replace(",", ".")));
        pos.setOpoeip(new BigDecimal(fields[12].replace(",", ".")));
        pos.setOpoeipe(fields[13]);
        pos.setOpoeipb(new BigDecimal(fields[14].replace(",", ".")));

        pos.setOpobem(fields[6].isEmpty() ? null : new BigDecimal(fields[6].replace(",", ".")));
        pos.setOpobee(fields[7].isEmpty() ? null : fields[7]);
        pos.setOpomob(fields[8].isEmpty() ? null : new BigDecimal(fields[8].replace(",", ".")));
        pos.setOpomoe(fields[9].isEmpty() ? null : fields[9]);
        pos.setOpogza(fields[11].isEmpty() ? null : new BigDecimal(fields[11].replace(",", ".")));
        pos.setOpomws(fields[15].isEmpty() ? null : new BigDecimal(fields[15].replace(",", ".")));

        return pos;
    }

}
