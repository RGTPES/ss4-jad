package org.example;

public class b2 {
    public static class AgeValidator {

        public boolean isValidAge(int age) {
            if (age < 0) {
                throw new IllegalArgumentException("Age cannot be negative");
            }
            return age >= 18;
        }
    }
}
