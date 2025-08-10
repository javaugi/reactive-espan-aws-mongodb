/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.sisllc.instaiml.config;

import com.mongodb.ConnectionString;
import com.mongodb.MongoClientSettings;
import com.mongodb.reactivestreams.client.MongoClient;
import com.mongodb.reactivestreams.client.MongoClients;
import com.sisllc.instaiml.config.DatabaseProperties.ProfileSetting;
import jakarta.annotation.PostConstruct;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import lombok.extern.slf4j.Slf4j;
import org.bson.codecs.configuration.CodecRegistries;
import org.bson.codecs.configuration.CodecRegistry;
import org.bson.codecs.jsr310.Jsr310CodecProvider;
import org.bson.codecs.pojo.PojoCodecProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;
import org.springframework.core.env.Profiles;
import org.springframework.data.mongodb.ReactiveMongoDatabaseFactory;
import org.springframework.data.mongodb.ReactiveMongoTransactionManager;
import org.springframework.data.mongodb.core.ReactiveMongoTemplate;
import org.springframework.data.mongodb.core.SimpleReactiveMongoDatabaseFactory;
import org.springframework.transaction.ReactiveTransactionManager;
import org.springframework.transaction.reactive.TransactionalOperator;

@Slf4j
@Configuration
public class DatabaseConfig {

    @Autowired
    protected DatabaseProperties dbProps;

    @Autowired
    private Environment env;
    
    private ProfileSetting profileSetting;
    
    @PostConstruct
    public void init() {
        log.debug("DatabaseConfig profiles {}", Arrays.toString(env.getActiveProfiles()));
        if (env.getActiveProfiles() == null || env.getActiveProfiles().length == 0
            || env.acceptsProfiles(ProfileTestConfig.TEST_PROFILES)) {
            profileSetting = ProfileSetting.TEST;
        } else if (env.acceptsProfiles(Profiles.of(ProfileProdConfig.PROD_PROFILE))) {
           profileSetting = ProfileSetting.PROD;
        } else {
            profileSetting = ProfileSetting.TEST;
        }
        
        dbProps.setupBaseDbProps(profileSetting);
        log.debug("DatabaseConfig props {}", dbProps);
    }

    /*
    @Bean
    public CodecRegistry codecRegistry() {
        return CodecRegistries.fromRegistries(
            CodecRegistries.fromProviders(
                new Jsr310CodecProvider(),
                PojoCodecProvider.builder().automatic(true).build()
            ),
            MongoClientSettings.getDefaultCodecRegistry()
        );
    }
    // */
    @Bean
    public CodecRegistry codecRegistry() {
        return CodecRegistries.fromRegistries(
            MongoClients.getDefaultCodecRegistry(),
            CodecRegistries.fromProviders(
                new Jsr310CodecProvider(),
                PojoCodecProvider.builder().automatic(true).build()
            )
        );
    }
    
    //return MongoClients.create("mongodb://localhost:27017/testdb");
    @Bean
    public MongoClient reactiveMongoClient() {
        ConnectionString connString = new ConnectionString(dbProps.getUrl());
        MongoClientSettings settings = MongoClientSettings.builder()
            .applyConnectionString(connString)
            .applyToConnectionPoolSettings(builder
                -> builder.maxSize(dbProps.getPoolMaxSize()).minSize(dbProps.getPoolMinSize())) // Connection pool
            .applyToSocketSettings(builder
                -> builder.connectTimeout(dbProps.getConnTimeout(), TimeUnit.MILLISECONDS)) // Timeout
            .codecRegistry(codecRegistry())
            .build();
        return MongoClients.create(settings);
    }

    @Bean
    public ReactiveMongoTemplate reactiveMongoTemplate() {
        return new ReactiveMongoTemplate(reactiveMongoClient(), dbProps.getDatabaseUsed());
    }

    @Bean
    public ReactiveMongoDatabaseFactory reactiveMongoDatabaseFactory() {
        return new SimpleReactiveMongoDatabaseFactory(MongoClients.create(dbProps.getUrl()), dbProps.getDatabaseUsed());
    }

    @Bean
    public ReactiveTransactionManager reactiveTransactionManager(ReactiveMongoDatabaseFactory dbFactory) {
        return new ReactiveMongoTransactionManager(dbFactory);
    }

    @Bean
    public TransactionalOperator transactionalOperator(ReactiveTransactionManager txManager) {
        return TransactionalOperator.create(txManager);
    }

}
