package org.example;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class b5Test {

    private b5.User user;
    private b5.PermissionService permissionService = new b5.PermissionService();

    @AfterEach
    void tearDown() {
        user = null;
    }

    @Test
    void testAdminPermissions() {
        user = new b5.User("admin1", b5.Role.ADMIN);

        assertAll(
                () -> assertTrue(permissionService.canPerformAction(user, b5.Action.DELETE_USER)),
                () -> assertTrue(permissionService.canPerformAction(user, b5.Action.LOCK_USER)),
                () -> assertTrue(permissionService.canPerformAction(user, b5.Action.VIEW_PROFILE))
        );
    }

    @Test
    void testModeratorPermissions() {
        user = new b5.User("moderator1", b5.Role.MODERATOR);

        assertAll(
                () -> assertFalse(permissionService.canPerformAction(user, b5.Action.DELETE_USER)),
                () -> assertTrue(permissionService.canPerformAction(user, b5.Action.LOCK_USER)),
                () -> assertTrue(permissionService.canPerformAction(user, b5.Action.VIEW_PROFILE))
        );
    }

    @Test
    void testUserPermissions() {
        user = new b5.User("user1", b5.Role.USER);

        assertAll(
                () -> assertFalse(permissionService.canPerformAction(user, b5.Action.DELETE_USER)),
                () -> assertFalse(permissionService.canPerformAction(user, b5.Action.LOCK_USER)),
                () -> assertTrue(permissionService.canPerformAction(user, b5.Action.VIEW_PROFILE))
        );
    }

    @Test
    void testNullUser() {
        assertFalse(permissionService.canPerformAction(null, b5.Action.VIEW_PROFILE));
    }

    @Test
    void testNullAction() {
        user = new b5.User("user1", b5.Role.USER);
        assertFalse(permissionService.canPerformAction(user, null));
    }
}