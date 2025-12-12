package com.doescher.SentineLog.config;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import com.mongodb.ConnectionString;
import com.mongodb.MongoClientSettings;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.config.AbstractMongoClientConfiguration;
import org.springframework.data.mongodb.core.MongoTemplate;

@Configuration
public class MongoConfig extends AbstractMongoClientConfiguration {

    @Value("${MONGO_HOST:localhost}")
    private String mongoHost;

    @Value("${MONGO_USER}")
    private String mongoUser;

    @Value("${MONGO_PASS}")
    private String mongoPass;

    @Override
    protected String getDatabaseName() {
        return "sentinelog_db";
    }

    @Bean
    public MongoClient mongoClient() {
        String encodedUser = URLEncoder.encode(mongoUser, StandardCharsets.UTF_8);
        String encodedPass = URLEncoder.encode(mongoPass, StandardCharsets.UTF_8);

        String connectionString = String.format(
                "mongodb://%s:%s@%s:27017/sentinelog_db?authSource=admin",
                encodedUser, encodedPass, mongoHost
        );

        return MongoClients.create(connectionString);
    }

    @Bean
    public MongoTemplate mongoTemplate(MongoClient mongoClient) {
        return new MongoTemplate(mongoClient, "sentinelog");
    }
}