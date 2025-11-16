package org.socialApp.service;

import org.socialApp.model.User;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

public class AuthServiceTest {
    @Test
    void testLoginSuccess() {
        AuthService auth = new AuthService();
        Optional<User> u = auth.loginUser("raja", "1234");
        assertTrue(u.isPresent());
    }

    @Test
    void testLoginFailure() {
        AuthService auth = new AuthService();
        Optional<User> u = auth.loginUser("raja", "wrongpass");
        assertFalse(u.isPresent());
    }



}
