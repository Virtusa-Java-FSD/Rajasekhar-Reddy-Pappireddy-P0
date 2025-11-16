package org.socialApp.model;

public class Friend {
    private long userId;
    private long friendUserId;

    public Friend(long userId, long friendUserId) {
        this.userId = userId;
        this.friendUserId = friendUserId;
    }

    public long getUserId() { return userId; }
    public long getFriendUserId() { return friendUserId; }
}
