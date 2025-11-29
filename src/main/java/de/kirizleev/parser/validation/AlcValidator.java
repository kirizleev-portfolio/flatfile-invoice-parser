package de.kirizleev.parser.validation;

import de.kirizleev.parser.AbstractValidator;
import de.kirizleev.parser.model.Alc;

import java.math.BigDecimal;

/**
 * Validator for ALC records.
 * Runs all field checks and returns an Alc object.
 */

public class AlcValidator extends AbstractValidator{

    public AlcValidator(String[] fields, int lineNumber){
        super(fields, lineNumber);
    }

    /**
     * Executes all validation steps in the defined order and
     * returns a mapped Alc record.
     */
    public Alc validate(){
        validateRequiredFields();
        validateLengthOfFields();
        validateFormats();
        validateSpecialFields();
        validateOptionalFields();
        return mapFieldsToRecord();
    }

    private void validateRequiredFields() {
        if (fields[1].isEmpty()) {
            markInvalid("OZAKZA required");
        }
        if (fields[2].isEmpty()) {
            markInvalid("OZAART required");
        }
        if (fields[3].isEmpty()) {
            markInvalid("OZAPRO required");
        }
        if (fields[5].isEmpty()) {
            markInvalid("OZAPROR required");
        }
    }

    private void validateLengthOfFields() {
        if (fields[0].length() != 3) {
            markInvalid("RECID is not 3 symbols long");
        }
        if (fields[1].length() != 1) {
            markInvalid("OZAKZA is not one symbol long");
        }
        if (fields[2].length() > 3 || fields[2].length() < 2) {
            markInvalid("OZAART length is longer than 3 symbols or less than 2 symbols");
        }
        if (fields[3].length() > 6 || fields[3].length() < 4) {
            markInvalid("OZAPRO length is longer than 6 symbols or less than 4 symbols");
        }
        if (fields[5].length() > 15 || fields[5].length() < 4) {
            markInvalid("OZAPROR length is longer than 15 symbols or less than 4 symbols");
        }
    }

    private void validateFormats() {
        validateAlcBigDecimal(fields[3], "OZAPRO");
        validateAlcBigDecimal(fields[5], "OZAPROR");
    }

    /**
     * Validates a decimal field used in ALC records.
     * Allowed format: "1234,56" – always positiv, one comma, two fraction digits.
     */
    private void validateAlcBigDecimal(String field, String fieldName) {
        try {
            new BigDecimal(field.replace(",", "."));
        } catch (NumberFormatException nfe) {
            markInvalid("The field " + fieldName
                    + " is not in the right BigDecimal format. Exception: " + nfe);
            return;
        }

        String[] partsOfField = field.split(",");
        if (partsOfField.length > 2) {
            markInvalid("There is more than one comma in the field");
        }
        if (partsOfField[1].length() != 2) {
            markInvalid("There is more than two digits after comma");
        }
        if (field.startsWith("-")) {
            markInvalid("The field " + fieldName + " is negative, which is not allowed for ALCs");
        }
    }

    private void validateOptionalFields() {
        if (!fields[6].isEmpty()){
            if (fields[6].length() > 5 || fields[6].length() < 4) {
                markInvalid("OZAMWS length is longer than 5 symbols or less than 4 symbols");
            }
            validateAlcBigDecimal(fields[6], "OZAMWS");
        }
    }

    private void validateSpecialFields() {

        // Business rule: if OZAPRO > 0, OZAPROB is required
        if (!fields[3].isEmpty() && isValid()){
            BigDecimal ozapro = new BigDecimal(fields[3].replace(",", "."));
            if (ozapro.compareTo(BigDecimal.ZERO) > 0) {
                if (fields[4].isEmpty()) {
                    markInvalid("OZAPROB required, because OZAPRO is not empty and more than 0");
                }
                if (fields[4].length() > 15 || fields[4].length() < 4) {
                    markInvalid("OZAPROB length is longer than 15 symbols or less than 4 symbols");
                }
                validateAlcBigDecimal(fields[4], "OZAPROB");
            }
        }
    }

    private Alc mapFieldsToRecord(){
        if (!isValid()) {
            return null;
        }

        Alc alc = new Alc();

        alc.setRecid(fields[0]);
        alc.setOzakza(fields[1]);
        alc.setOzaart(fields[2]);
        alc.setOzapro(new BigDecimal(fields[3].replace(",",".")));
        alc.setOzapror(new BigDecimal(fields[5].replace(",",".")));

        alc.setOzaprob(fields[4].isEmpty() ? null : new BigDecimal(fields[4].replace(",", ".")));
        alc.setOzamws(fields[6].isEmpty() ? null : new BigDecimal(fields[6].replace(",", ".")));

        return alc;
    }
}
