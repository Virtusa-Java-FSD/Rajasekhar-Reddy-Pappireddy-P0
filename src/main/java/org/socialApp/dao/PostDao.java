package org.socialApp.dao;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import org.bson.types.ObjectId;
import org.socialApp.config.MongoConn;

import java.util.ArrayList;
import java.util.List;

import static com.mongodb.client.model.Filters.eq;

public class PostDao {

    private final MongoCollection<Document> posts;

    public PostDao() {
        MongoDatabase db = MongoConn.getConnection();
        posts = db.getCollection("posts");
    }

    // Create post
    public void addPost(long userId, String content) {
        Document doc = new Document("userId", userId)
                .append("content", content)
                .append("timestamp", System.currentTimeMillis())
                .append("likes", new ArrayList<Long>());  // start with empty likes list
        posts.insertOne(doc);
    }

    // View all posts (with ID + like count)
    public List<String> getAllPosts() {
        List<String> result = new ArrayList<>();

        for (Document d : posts.find().sort(new Document("timestamp", -1))) {

            String id = d.getObjectId("_id").toHexString();
            long uid = d.getLong("userId");
            String text = d.getString("content");
            List<Long> likes = d.getList("likes", Long.class);

            int likeCount = (likes == null) ? 0 : likes.size();

            result.add(id + " | User " + uid + ": " + text + " | Likes: " + likeCount);
        }
        return result;
    }

    // Like a post
    public boolean likePost(String postId, long userId) {
        Document post = posts.find(eq("_id", new ObjectId(postId))).first();

        if (post == null) return false;

        List<Long> likes = post.getList("likes", Long.class);
        if (likes == null) likes = new ArrayList<>();

        // prevent duplicate likes
        if (likes.contains(userId)) return false;

        likes.add(userId);

        posts.updateOne(
                eq("_id", new ObjectId(postId)),
                new Document("$set", new Document("likes", likes))
        );

        return true;
    }
}
