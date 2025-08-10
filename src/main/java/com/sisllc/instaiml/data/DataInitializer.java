/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.sisllc.instaiml.data;

import com.mongodb.reactivestreams.client.MongoClient;
import com.mongodb.reactivestreams.client.MongoDatabase;
import com.sisllc.instaiml.config.DatabaseProperties;
import com.sisllc.instaiml.service.InsurancePricingAnalyticalService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.bson.Document;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringBootVersion;
import org.springframework.data.mongodb.core.ReactiveMongoTemplate;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Slf4j
@RequiredArgsConstructor
@Component
public class DataInitializer implements ApplicationRunner{
    private static final String TRUNC_TABLE = "TRUNCATE TABLE %s CASCADE";
    
    private final DatabaseProperties dbProps;
    private final DataGeneratorService dataGenService;
    private final InsurancePricingAnalyticalService anylyticalService;
    private final ReactiveMongoTemplate template;
    private final MongoClient mongoClient;
    
    private String databaseUsed;
    private boolean truncateData;
    
    @Override
    public void run(ApplicationArguments args) {
        log.debug("DataInitializer Spring Boot {} skipDataInit {} database {}", SpringBootVersion.getVersion(), dbProps.getSkipDataInit(), dbProps.getDatabaseUsed());
        if (dbProps.getSkipDataInit()) {
            return;
        }
        this.databaseUsed = dbProps.getDatabaseUsed();
        this.truncateData = dbProps.getTruncateTestData();

        log.debug("createTables ... ");  
        createTables();
        log.debug("Done createTables ");  

        if (dbProps.getSetupTestUserOnly()) {
            dataGenService.seedDataUserOnly();
        } else {
            dataGenService.seedData();
        }
        log.debug("Done seedData ");  
        anylyticalService.performAnalytics();
        log.debug("Done all DataInitializer Spring Boot {} database {}", SpringBootVersion.getVersion(), this.databaseUsed);  
    }

    /**
     * Ensures the model collection exists and is empty. - If collection doesn't
     * exist, creates it. - If collection exists and has data, truncates it if
     * the truncateData is true.
     */
    protected void createTables() {
        for (String model : DDL_TABLES) {
            prepareUserCollection(model)
                .subscribe(
                    unused -> log.debug("✅ {} collection ready.", model),
                    err -> log.error("❌ Failed to prepare collection: {}", model, err)
                );
        }
    }

    public Mono<Object> prepareUserCollection(String model) {
        return template.collectionExists(model)
            .flatMap(collectionExists -> {
                if (collectionExists) {
                    // Collection exists → check if it has data
                    return template.count(new Query(), model)
                        .flatMap(count -> {
                        if (count > 0 && this.truncateData) {
                            // Truncate if data exists
                                return template.remove(new Query(), model).then();
                            } else {
                            return Mono.empty(); // Do nothing (already empty)
                            }
                        });
                } else {
                    // Collection doesn't exist → create it
                    return template.createCollection(model);
                }
            });
    }

    public Mono<Void> prepareUserCollectionByMonglClient(String model) {
        MongoDatabase database = mongoClient.getDatabase(this.databaseUsed);

        return Mono.from(database.listCollectionNames())
            .filter(collectionNames -> collectionNames.contains(model))
            .hasElement()
            .flatMap(collectionExists -> {
                if (collectionExists) {
                    // Collection exists → check if it has data
                    return Mono.from(database.getCollection(model).countDocuments())
                        .flatMap(count -> {
                            if (count > 0) {
                                // Truncate if data exists
                                return Mono.from(database.getCollection(model).deleteMany(new Document()));
                            } else {
                                return Mono.empty(); // Already empty
                            }
                        });
                } else {
                    // Create collection if it doesn't exist
                    return Mono.from(database.createCollection(model));
                }
            })
            .then();
    }

    public static final List<String> DDL_TABLES = List.of("users", "patients", "medications", "physicians", "pharmacies",
        "drugInventories", "prescriptions", "insuranceCompanies", "insuranceProviders", "insurancePlans", 
        "members", "patientMembers", "planPricings", "coverageDetails", "geographicPricings", "claimsData");
}
