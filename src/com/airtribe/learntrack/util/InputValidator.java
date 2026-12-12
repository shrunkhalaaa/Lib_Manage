package com.airtribe.learntrack.util;

public class InputValidator {

    // Check whether a string is empty
    public static boolean isNotEmpty(String value) {
        return value != null && !value.trim().isEmpty();
    }

    // Check whether a number is positive
    public static boolean isPositive(int value) {
        return value > 0;
    }

    // Check whether email is valid (basic check)
    public static boolean isValidEmail(String email) {
        return email != null
                && email.contains("@")
                && email.contains(".");
    }
}
