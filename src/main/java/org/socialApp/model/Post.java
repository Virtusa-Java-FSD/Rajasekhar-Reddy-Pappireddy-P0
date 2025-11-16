package org.socialApp.model;

public class Post {
    private long userId;
    private String content;

    public Post(long userId, String content) {
        this.userId = userId;
        this.content = content;
    }

    public long getUserId() {
        return userId;
    }

    public String getContent() {
        return content;
    }
}
