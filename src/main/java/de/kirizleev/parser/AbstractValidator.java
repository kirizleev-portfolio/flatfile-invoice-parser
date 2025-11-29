package de.kirizleev.parser;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Currency;
import java.util.logging.Logger;
import java.math.BigDecimal;


/**
 * Base class for all record validators.
 * Provides common helper methods for numeric, date and currency checks.
 */

public abstract class AbstractValidator {
    protected final String[] fields;
    protected final int lineNumber;

    protected boolean valid = true;

    private static final Logger LOG = Logger.getLogger(AbstractValidator.class.getName());

    protected AbstractValidator(String[] fields, int lineNumber) {
        this.fields = fields;
        this.lineNumber = lineNumber;
    }

    protected void markInvalid(String message) {
        LOG.warning("Line " + lineNumber + ": " + message);
        valid = false;
    }

    protected boolean isValid() {
        return valid;
    }

    protected void validateBigDecimal(String field, String fieldName) {
        try {
            new BigDecimal(field.replace(",", "."));
        } catch (NumberFormatException nfe) {
            markInvalid("The field " + fieldName
                    + " is not in the right BigDecimal format. Exception: " + nfe);
            return;
        }

        if (field.contains(",")) {
            String[] partsOfField = field.split(",");
            if (partsOfField.length > 2)
                markInvalid("There is more than one comma in the field");
            if (partsOfField[1].length() != 2)
                markInvalid("There is more than two digits after comma");
        }
    }

    protected void validateDate(String field, String fieldName) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        try {
            LocalDate.parse(field, formatter);
        } catch (RuntimeException re) {
            markInvalid("The field " + fieldName
                    + " is not in the right date format (expected yyyy-MM-dd). " + re);
        }
    }

    protected void validateCurrency(String field, String fieldName) {
        try {
            Currency.getInstance(field);
        } catch (IllegalArgumentException iae) {
            markInvalid("The field " + fieldName
                    + " is not in the right currency ISO-4217 format. Exception: " + iae);
        }
    }

    protected void validateInt(String field, String fieldName) {
        try {
            Integer.parseInt(field);
        } catch (NumberFormatException nfe) {
            markInvalid("The field " + fieldName
                    + " is not in the right integer format. Exception: " + nfe);
        }
    }
}
