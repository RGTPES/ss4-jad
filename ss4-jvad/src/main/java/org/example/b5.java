package org.example;

public class b5 {

    enum Role {
        ADMIN, MODERATOR, USER
    }

    enum Action {
        DELETE_USER, LOCK_USER, VIEW_PROFILE
    }

    public static class User {
        private String username;
        private Role role;

        public User(String username, Role role) {
            this.username = username;
            this.role = role;
        }

        public String getUsername() {
            return username;
        }

        public Role getRole() {
            return role;
        }
    }

    public static class PermissionService {

        public boolean canPerformAction(User user, Action action) {
            if (user == null || action == null) {
                return false;
            }

            switch (user.getRole()) {
                case ADMIN:
                    return true;

                case MODERATOR:
                    return action == Action.LOCK_USER || action == Action.VIEW_PROFILE;

                case USER:
                    return action == Action.VIEW_PROFILE;

                default:
                    return false;
            }
        }
    }
}