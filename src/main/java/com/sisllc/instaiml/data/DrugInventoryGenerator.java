/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.sisllc.instaiml.data;

import com.sisllc.instaiml.model.DrugInventory;
import java.util.UUID;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.mongodb.core.ReactiveMongoTemplate;

@Slf4j
public class DrugInventoryGenerator extends DataGeneratorBase {

    public static DrugInventory generate(String pharmacyId, String medicationId) {
        DrugInventory drugInventory =  DrugInventory.builder()
            .id(UUID.randomUUID().toString())
            .pharmacyId(pharmacyId)
            .medicationId(medicationId)
            .quantity(NET_FAKER.number().numberBetween(15, 100))
            .reorderThreshold(NET_FAKER.number().numberBetween(10, 20))
            .createdDate(getInstant(100, 300))
            .updatedDate(getInstant(30, 100))
            .build();
        
        return drugInventory;
    }    
       
    public static DrugInventory generate(ReactiveMongoTemplate template, String pharmacyId, String medicationId) {
        DrugInventory drugInventory = generate(pharmacyId, medicationId);
        
        template.insert(drugInventory).subscribe();
        return drugInventory;
    }
}
