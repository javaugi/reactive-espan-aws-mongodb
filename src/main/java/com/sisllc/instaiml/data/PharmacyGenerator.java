/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.sisllc.instaiml.data;

import com.sisllc.instaiml.model.Pharmacy;
import java.util.UUID;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.mongodb.core.ReactiveMongoTemplate;

@Slf4j
public class PharmacyGenerator extends DataGeneratorBase {
     
    public static Pharmacy generate() {
        Pharmacy pharmacy = Pharmacy.builder()
            .id(UUID.randomUUID().toString())
            .pharmacyCode("PHAR-" + NET_FAKER.number().digits(6))
            .name("PHARMA " + NET_FAKER.address().streetName())
            .email(NET_FAKER.internet().emailAddress())
            .phone(NET_FAKER.phoneNumber().phoneNumber())
            .address(NET_FAKER.address().fullAddress())
            .createdDate(getInstant(100, 300))
            .updatedDate(getInstant(30, 100))
            .build();
        
        return pharmacy;
    }     
    
    public static Pharmacy generate(ReactiveMongoTemplate template) {
        Pharmacy pharmacy = generate();
        
        template.insert(pharmacy).subscribe();
        return pharmacy;
    }
}
