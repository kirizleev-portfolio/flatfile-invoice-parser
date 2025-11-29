package de.kirizleev.parser.validation;

import de.kirizleev.parser.AbstractValidator;
import de.kirizleev.parser.model.Text;

/**
 * Checks mandatory fields for TEXT records, length constraints and
 * maps a valid line into a link object.
 */

public class TextValidator extends AbstractValidator {

    public TextValidator(String[] fields, int lineNumber) {
        super(fields, lineNumber);
    }

    /**
     * Runs all validation steps for a TEXT record and returns
     * the mapped Text instance.
     * <p>
     * throws IllegalArgumentException if any TEXT field violates the documentation
     */

    public Text validate() {
        validateRequiredFields();
        validateLengthOfFields();
        validateOptionalFields();
        return mapFieldsToRecord();
    }

    private void validateRequiredFields() {
        if (fields[1].isEmpty()) {
            markInvalid("OTXTXT1 required");
        }
        if (fields[6].isEmpty()) {
            markInvalid("OTXLNG required");
        }
    }

    private void validateLengthOfFields() {
        if (fields[0].length() != 4) {
            markInvalid("RECID is not 4 symbols long");
        }
        if (fields[1].length() > 70) {
            markInvalid("OTXTXT1 is too long");
        }
        if (fields[6].length() > 3 || fields[6].length() < 2) {
            markInvalid("OTXLNG length is longer than 3 symbols or less than 2 symbols");
        }
    }

    private void validateOptionalFields() {
        if (!fields[2].isEmpty()) {
            if (fields[2].length() > 70) {
                markInvalid("OTXTXT2 is too long");
            }
        }
        if (!fields[3].isEmpty()) {
            if (fields[3].length() > 70) {
                markInvalid("OTXTXT3 is too long");
            }
        }
        if (!fields[4].isEmpty()) {
            if (fields[4].length() > 70) {
                markInvalid("OTXTXT4 is too long");
            }
        }
        if (!fields[5].isEmpty()) {
            if (fields[5].length() > 70) {
                markInvalid("OTXTXT5 is too long");
            }
        }
    }

    /**
     * Maps the validated flatfile fields into a Text object.
     */

    private Text mapFieldsToRecord() {
        Text text = new Text();

        text.setRecid(fields[0]);
        text.setOtxtxt1(fields[1]);
        text.setOtxlng(fields[6]);

        text.setOtxtxt2(fields[2].isEmpty() ? null : fields[2]);
        text.setOtxtxt3(fields[3].isEmpty() ? null : fields[3]);
        text.setOtxtxt4(fields[4].isEmpty() ? null : fields[4]);
        text.setOtxtxt5(fields[5].isEmpty() ? null : fields[5]);

        return (isValid()) ? text : null;
    }

}
