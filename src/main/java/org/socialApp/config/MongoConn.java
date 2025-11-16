package org.socialApp.config;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;

public class MongoConn {

    private static MongoDatabase db;

    private MongoConn() {}

    public static MongoDatabase getConnection() {
        if (db == null) {
            MongoClient client = MongoClients.create("mongodb://localhost:27017");
            db = client.getDatabase("social_app");
        }
        return db;
    }
}
