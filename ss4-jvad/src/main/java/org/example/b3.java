package org.example;

public class b3 {
    public static class UserProcessor {

        public String processEmail(String email) {

            if (email == null || !email.contains("@")) {
                throw new IllegalArgumentException("Invalid email format");
            }

            String[] parts = email.split("@");

            if (parts.length != 2 || parts[1].isEmpty()) {
                throw new IllegalArgumentException("Invalid email format");
            }

            return email.toLowerCase();
        }
    }
}
