package org.example;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class b6Test {

    private final b6.UserService userService = new b6.UserService();

    @Test
    void shouldUpdateProfileSuccessfullyWhenEmailAndBirthDateAreValid() {
        b6.User existingUser = new b6.User("trung", "old@gmail.com", LocalDate.of(2004, 1, 10));
        b6.UserProfile newProfile = new b6.UserProfile("new@gmail.com", LocalDate.of(2003, 5, 20));

        List<b6.User> allUsers = new ArrayList<>();
        allUsers.add(existingUser);
        allUsers.add(new b6.User("an", "another@gmail.com", LocalDate.of(2000, 3, 15)));

        b6.User updatedUser = userService.updateProfile(existingUser, newProfile, allUsers);

        assertNotNull(updatedUser);
        assertEquals("new@gmail.com", updatedUser.getEmail());
        assertEquals(LocalDate.of(2003, 5, 20), updatedUser.getBirthDate());
    }

    @Test
    void shouldRejectUpdateWhenBirthDateIsInTheFuture() {
        b6.User existingUser = new b6.User("trung", "old@gmail.com", LocalDate.of(2004, 1, 10));
        b6.UserProfile newProfile = new b6.UserProfile("new@gmail.com", LocalDate.now().plusDays(1));

        List<b6.User> allUsers = new ArrayList<>();
        allUsers.add(existingUser);

        b6.User result = userService.updateProfile(existingUser, newProfile, allUsers);

        assertNull(result);
        assertEquals("old@gmail.com", existingUser.getEmail());
        assertEquals(LocalDate.of(2004, 1, 10), existingUser.getBirthDate());
    }

    @Test
    void shouldRejectUpdateWhenNewEmailAlreadyExistsForAnotherUser() {
        b6.User existingUser = new b6.User("trung", "old@gmail.com", LocalDate.of(2004, 1, 10));
        b6.UserProfile newProfile = new b6.UserProfile("taken@gmail.com", LocalDate.of(2002, 8, 8));

        List<b6.User> allUsers = new ArrayList<>();
        allUsers.add(existingUser);
        allUsers.add(new b6.User("an", "taken@gmail.com", LocalDate.of(2001, 2, 2)));

        b6.User result = userService.updateProfile(existingUser, newProfile, allUsers);

        assertNull(result);
        assertEquals("old@gmail.com", existingUser.getEmail());
        assertEquals(LocalDate.of(2004, 1, 10), existingUser.getBirthDate());
    }

    @Test
    void shouldAllowUpdateWhenEmailRemainsUnchanged() {
        b6.User existingUser = new b6.User("trung", "same@gmail.com", LocalDate.of(2004, 1, 10));
        b6.UserProfile newProfile = new b6.UserProfile("same@gmail.com", LocalDate.of(2000, 12, 12));

        List<b6.User> allUsers = new ArrayList<>();
        allUsers.add(existingUser);
        allUsers.add(new b6.User("an", "other@gmail.com", LocalDate.of(2001, 2, 2)));

        b6.User result = userService.updateProfile(existingUser, newProfile, allUsers);

        assertNotNull(result);
        assertEquals("same@gmail.com", result.getEmail());
        assertEquals(LocalDate.of(2000, 12, 12), result.getBirthDate());
    }

    @Test
    void shouldUpdateSuccessfullyWhenEmailIsValidAndUserListIsEmpty() {
        b6.User existingUser = new b6.User("trung", "old@gmail.com", LocalDate.of(2004, 1, 10));
        b6.UserProfile newProfile = new b6.UserProfile("valid@gmail.com", LocalDate.of(2002, 6, 6));

        List<b6.User> allUsers = new ArrayList<>();

        b6.User result = userService.updateProfile(existingUser, newProfile, allUsers);

        assertNotNull(result);
        assertEquals("valid@gmail.com", result.getEmail());
        assertEquals(LocalDate.of(2002, 6, 6), result.getBirthDate());
    }

    @Test
    void shouldRejectUpdateWhenEmailIsDuplicatedAndBirthDateIsInTheFuture() {
        b6.User existingUser = new b6.User("trung", "old@gmail.com", LocalDate.of(2004, 1, 10));
        b6.UserProfile newProfile = new b6.UserProfile("taken@gmail.com", LocalDate.now().plusDays(5));

        List<b6.User> allUsers = new ArrayList<>();
        allUsers.add(existingUser);
        allUsers.add(new b6.User("an", "taken@gmail.com", LocalDate.of(2001, 2, 2)));

        b6.User result = userService.updateProfile(existingUser, newProfile, allUsers);

        assertNull(result);
        assertEquals("old@gmail.com", existingUser.getEmail());
        assertEquals(LocalDate.of(2004, 1, 10), existingUser.getBirthDate());
    }
}