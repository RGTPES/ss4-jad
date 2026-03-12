package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class b1Test {

    @Test
    void TC01_validUsername() {
        UserValidator validator = new UserValidator();
        assertTrue(validator.isValidUsername("user123"));
    }

    @Test
    void TC02_usernameTooShort() {
        UserValidator validator = new UserValidator();
        assertFalse(validator.isValidUsername("abc"));
    }

    @Test
    void TC03_usernameHasSpace() {
        UserValidator validator = new UserValidator();
        assertFalse(validator.isValidUsername("user name"));
    }
}