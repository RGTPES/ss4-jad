package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class b2Test {
    @Test
    void TC01_age18_valid() {
        b2.AgeValidator validator = new b2.AgeValidator();
        boolean result = validator.isValidAge(18);
        assertEquals(true, result);
    }

    @Test
    void TC02_age17_invalid() {
        b2.AgeValidator validator = new b2.AgeValidator();
        boolean result = validator.isValidAge(17);
        assertEquals(false, result);
    }

    @Test
    void TC03_negativeAge_exception() {
        b2.AgeValidator validator = new b2.AgeValidator();
        assertThrows(IllegalArgumentException.class, () -> {
            validator.isValidAge(-1);
        });
    }
}
