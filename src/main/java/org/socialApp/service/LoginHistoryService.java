package org.socialApp.service;

import org.socialApp.dao.LoginHistoryDao;
import java.util.List;

public class LoginHistoryService {

    private final LoginHistoryDao dao = new LoginHistoryDao();

    public void saveLogin(long userId) {
        dao.saveLogin(userId, "127.0.0.1", "Java Console App");
    }

    public List<String> viewHistory(long userId) {
        return dao.getHistory(userId);
    }
}
