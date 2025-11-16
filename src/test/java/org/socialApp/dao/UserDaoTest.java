package org.socialApp.dao;

import org.socialApp.model.User;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class UserDaoTest {


    @Test
    void testInsertUser() {
        UserDao dao = new UserDao();

        User u = new User();
        u.setUsername("uniqueUser002");
        u.setFullName("Some Name");
        u.setEmail("unique001@gmaill.com");
        u.setPasswordHash("123456");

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
