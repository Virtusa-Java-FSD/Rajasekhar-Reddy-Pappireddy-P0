package org.socialApp.service;

import org.socialApp.dao.FriendDao;
import java.util.List;

public class FriendService {

    private final FriendDao dao = new FriendDao();

    public boolean addFriend(long userId, long friendId) {
        return dao.addFriend(userId, friendId);
    }

    public List<String> viewFriends(long userId) {
        return dao.getFriends(userId);
    }
}
