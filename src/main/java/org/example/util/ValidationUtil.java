package org.example.util;

import java.util.regex.Pattern;

public class ValidationUtil {

    public static boolean isValidName(String name) {
        return Pattern.matches("^[A-Za-z ]+$", name);
    }

    public static boolean isValidSalary(double salary) {
        return salary > 0;
    }
}

