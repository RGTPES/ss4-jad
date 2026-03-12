package org.example;

import java.time.LocalDate;
import java.util.List;

public class b6 {

    public static class User {
        private String username;
        private String email;
        private LocalDate birthDate;

        public User(String username, String email, LocalDate birthDate) {
            this.username = username;
            this.email = email;
            this.birthDate = birthDate;
        }

        public String getUsername() {
            return username;
        }

        public String getEmail() {
            return email;
        }

        public LocalDate getBirthDate() {
            return birthDate;
        }

        public void setEmail(String email) {
            this.email = email;
        }

        public void setBirthDate(LocalDate birthDate) {
            this.birthDate = birthDate;
        }
    }

    public static class UserProfile {
        private String email;
        private LocalDate birthDate;

        public UserProfile(String email, LocalDate birthDate) {
            this.email = email;
            this.birthDate = birthDate;
        }

        public String getEmail() {
            return email;
        }

        public LocalDate getBirthDate() {
            return birthDate;
        }
    }

    public static class UserService {

        public User updateProfile(User existingUser, UserProfile newProfile, List<User> allUsers) {
            if (existingUser == null || newProfile == null) {
                return null;
            }

            if (newProfile.getBirthDate() != null && newProfile.getBirthDate().isAfter(LocalDate.now())) {
                return null;
            }

            String newEmail = newProfile.getEmail();

            if (newEmail != null && !newEmail.equals(existingUser.getEmail())) {
                if (allUsers != null) {
                    for (User user : allUsers) {
                        if (user != null && user != existingUser && newEmail.equals(user.getEmail())) {
                            return null;
                        }
                    }
                }
            }

            existingUser.setEmail(newProfile.getEmail());
            existingUser.setBirthDate(newProfile.getBirthDate());
            return existingUser;
        }
    }
}