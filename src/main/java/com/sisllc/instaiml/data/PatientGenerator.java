/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.sisllc.instaiml.data;

import com.sisllc.instaiml.model.Patient;
import java.util.UUID;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.mongodb.core.ReactiveMongoTemplate;

@Slf4j
public class PatientGenerator extends DataGeneratorBase {

    public static Patient generate() {
        Patient patient = Patient.builder()
            .id(UUID.randomUUID().toString())
            .name(NET_FAKER.name().fullName())
            .birthDate(getInstant(20000, 10000))
            .email(NET_FAKER.internet().emailAddress())
            .phone(NET_FAKER.phoneNumber().phoneNumber())
            .address(NET_FAKER.address().fullAddress())
            .createdDate(getInstant(100, 300))
            .updatedDate(getInstant(30, 100))
            .build();
        
        return patient;
    }

    public static Patient generate(ReactiveMongoTemplate template) {
        Patient patient = generate();
        template.insert(patient).subscribe();
        return patient;
    }
}
