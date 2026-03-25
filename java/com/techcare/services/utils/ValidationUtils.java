package com.techcare.services.utils;

import android.util.Patterns;

public class ValidationUtils {

    public static boolean isValidEmail(String email) {
        return email != null && Patterns.EMAIL_ADDRESS.matcher(email).matches();
    }

    public static boolean isValidPhone(String phone) {
        if (phone == null || phone.trim().isEmpty()) {
            return false;
        }
        // Remove all non-digit characters
        String digits = phone.replaceAll("[^0-9]", "");
        // Check if it has at least 10 digits
        return digits.length() >= 10;
    }

    public static boolean isValidPassword(String password) {
        // Password must be at least 6 characters
        return password != null && password.length() >= 6;
    }

    public static boolean isValidEmailOrPhone(String input) {
        return isValidEmail(input) || isValidPhone(input);
    }

    public static String getPasswordStrength(String password) {
        if (password == null || password.length() < 6) {
            return "Weak";
        }

        boolean hasUpper = false, hasLower = false, hasDigit = false, hasSpecial = false;

        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c))
                hasUpper = true;
            else if (Character.isLowerCase(c))
                hasLower = true;
            else if (Character.isDigit(c))
                hasDigit = true;
            else
                hasSpecial = true;
        }

        int score = 0;
        if (hasUpper)
            score++;
        if (hasLower)
            score++;
        if (hasDigit)
            score++;
        if (hasSpecial)
            score++;
        if (password.length() >= 8)
            score++;

        if (score >= 4)
            return "Strong";
        if (score >= 2)
            return "Medium";
        return "Weak";
    }
}
