package org.socialApp.service;

import org.socialApp.dao.PostDao;
import java.util.List;

public class PostService {

    PostDao dao = new PostDao();

    public void createPost(long userId, String content) {
        dao.addPost(userId, content);
    }

    public List<String> viewFeed() {
        return dao.getAllPosts();
    }
    public boolean likePost(String postId, long userId) {
        return dao.likePost(postId, userId);
    }

}
