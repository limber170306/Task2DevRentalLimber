package org.example.devrental.persistence;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;

public class ConexionMongo {
    private static final String CONNECTION_STRING = "mongodb+srv://limber170306_db_user:DevRental123!@cluster0.4t5ewd5.mongodb.net/?appName=Cluster0";
    private static MongoClient mongoClient;
    private static MongoDatabase database;

    public static MongoDatabase getDatabase() {
        if (database == null) {
            mongoClient = MongoClients.create("mongodb+srv://limber170306_db_user:DevRental123!@cluster0.4t5ewd5.mongodb.net/?appName=Cluster0");
            database = mongoClient.getDatabase("devrental");
        }

        return database;
    }
}
