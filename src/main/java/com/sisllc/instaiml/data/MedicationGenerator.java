/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.sisllc.instaiml.data;

import com.sisllc.instaiml.model.Medication;
import java.util.UUID;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.mongodb.core.ReactiveMongoTemplate;

@Slf4j
public class MedicationGenerator extends DataGeneratorBase {

    public static Medication generate() {
        Medication medication = Medication.builder()
            .id(UUID.randomUUID().toString())
            .name(NET_FAKER.medical().medicineName())
            .description(NET_FAKER.medical().medicineName())
            .dosage(NET_FAKER.number().numberBetween(1, 3) + " per day")
            .unit(NET_FAKER.number().numberBetween(20, 300) + " mg")
            .createdDate(getInstant(100, 300))
            .updatedDate(getInstant(30, 100))
            .build();
        
        return medication;
    }
    
    public static Medication generate(ReactiveMongoTemplate template) {
        Medication medication = generate();
        template.insert(medication).subscribe();
        return medication;
    }
}
