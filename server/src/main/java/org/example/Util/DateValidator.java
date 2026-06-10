package org.example.Util;

import java.time.LocalDate;

public class DateValidator {
    private static final LocalDate MIN_DATE = LocalDate.of(2000, 1, 1);

    public static void validateDate(LocalDate date, String fieldName) {
        if (date != null && date.isBefore(MIN_DATE)) {
            throw new IllegalArgumentException(fieldName + " не может быть раньше " + MIN_DATE);
        }
    }
}