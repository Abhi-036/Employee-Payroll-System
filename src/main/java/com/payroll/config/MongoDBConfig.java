package com.payroll.config;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;

public class MongoDBConfig {
    private static MongoClient mongoClient;
    private static MongoDatabase database;

    // ✅ Your MongoDB Atlas connection string
    private static final String CONNECTION_STRING = "mongodb+srv://ABHI:abhisek09@cluster0.dadsmli.mongodb.net/";

    // ✅ Your database name
    private static final String DATABASE_NAME = "payroll_db";

    // ✅ Get database connection (singleton)
    public static MongoDatabase getDatabase() {
        if (database == null) {
            mongoClient = MongoClients.create(CONNECTION_STRING);
            database = mongoClient.getDatabase(DATABASE_NAME);
            System.out.println("✅ Connected to MongoDB Atlas: " + DATABASE_NAME);
        }
        return database;
    }

    // ✅ Close connection when done
    public static void closeConnection() {
        if (mongoClient != null) {
            mongoClient.close();
            System.out.println("🔒 MongoDB connection closed.");
        }
    }
}
