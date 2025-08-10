/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.sisllc.instaiml.data;

import com.sisllc.instaiml.model.Physician;
import java.util.UUID;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.mongodb.core.ReactiveMongoTemplate;

@Slf4j
public class PhysicianGenerator extends DataGeneratorBase {

    public static Physician generate() {
        Physician physician = Physician.builder()
            .id(UUID.randomUUID().toString())
            .name(NET_FAKER.name().fullName())
            .specialty(MED_SPECIALTIES.get(rand.nextInt(MED_SPECIALTIES.size())))
            .email(NET_FAKER.internet().emailAddress())
            .phone(NET_FAKER.phoneNumber().phoneNumber())
            .address(NET_FAKER.address().fullAddress())
            .createdDate(getInstant(100, 300))
            .updatedDate(getInstant(30, 100))
            .build();
        
        return physician;
    }    
    
    public static Physician generate(ReactiveMongoTemplate template) {
        Physician physician = generate();
        template.insert(physician).subscribe();
        return physician;
    }    

}
