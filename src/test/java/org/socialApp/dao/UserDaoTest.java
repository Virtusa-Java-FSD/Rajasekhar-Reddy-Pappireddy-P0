package org.socialApp.dao;

import org.socialApp.model.User;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class UserDaoTest {


    @Test
    void testInsertUser() {
        UserDao dao = new UserDao();

        User u = new User();
        u.setUsername("uniqueUser004");
        u.setFullName("Some Nameee");
        u.setEmail("unique004@gmaill.com");
        u.setPasswordHash("12345678");
        boolean result = dao.insertUser(u);
        assertTrue(result);
    }

    @Test
    void testFindByUsername() {
        UserDao dao = new UserDao();
        User result = dao.findByUsername("raja");
        assertNotNull(result);
        assertEquals("raja", result.getUsername());
    }
}
