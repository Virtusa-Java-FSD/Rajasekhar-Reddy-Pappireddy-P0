package org.socialApp.service;

import org.socialApp.dao.UserDao;
import org.socialApp.model.User;

import java.util.Optional;

public class AuthService {

    private final UserDao userDao = new UserDao();

    public boolean registerUser(String username, String fullName, String email, String password) {
        User user = new User();
        user.setUsername(username);
        user.setFullName(fullName);
        user.setEmail(email);
        user.setPasswordHash(password);

        return userDao.insertUser(user);
    }

    public Optional<User> loginUser(String username, String password) {
        try {
            User user = userDao.findByUsername(username);

            if (user == null) {
                System.out.println("Username not found!");
                return Optional.empty();
            }

            if (password.equals(user.getPasswordHash())) {
                System.out.println("Login successful!");
                return Optional.of(user);
            } else {
                System.out.println("Incorrect password!");
                return Optional.empty();
            }

        } catch (Exception e) {
            e.printStackTrace();
            return Optional.empty();
        }
    }
    public boolean userExists(long id) {
        return new UserDao().findById(id) != null;
    }

}
