package org.example;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
public class b4Test {
    b4.PasswordValidator validator = new b4.PasswordValidator();

    @Test
    void testStrongPassword() {
        assertEquals("Mạnh",
                validator.evaluatePasswordStrength("Abc123!@"));
    }

    @Test
    void testMediumPasswords() {
        assertAll(
                () -> assertEquals("Trung bình",
                        validator.evaluatePasswordStrength("abc123!@")),
                () -> assertEquals("Trung bình",
                        validator.evaluatePasswordStrength("ABC123!@")),
                () -> assertEquals("Trung bình",
                        validator.evaluatePasswordStrength("Abcdef!@")),
                () -> assertEquals("Trung bình",
                        validator.evaluatePasswordStrength("Abc12345")));
    }

    @Test
    void testWeakPasswords() {
        assertAll(
                () -> assertEquals("Yếu",
                        validator.evaluatePasswordStrength("Ab1!")),
                () -> assertEquals("Yếu",
                        validator.evaluatePasswordStrength("password")),
                () -> assertEquals("Yếu",
                        validator.evaluatePasswordStrength("ABC12345")));
    }
}
