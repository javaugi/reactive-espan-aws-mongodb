/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.sisllc.instaiml.data;

import com.sisllc.instaiml.model.InsuranceProvider;
import java.util.UUID;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.mongodb.core.ReactiveMongoTemplate;

@Slf4j
public class InsuranceProviderGenerator extends DataGeneratorBase {

    public static InsuranceProvider generate() {
        InsuranceProvider insuranceProvider = InsuranceProvider.builder()
            .id(UUID.randomUUID().toString())
            .providerName(NET_FAKER.company().name())
            .specialty(NET_FAKER.company().name())
            .networkStatus(NET_FAKER.options().option("In-Network", "Out-of-Network"))
            .build();
        
        return insuranceProvider;
    }    
    
    public static InsuranceProvider generate(ReactiveMongoTemplate template) {
        InsuranceProvider insuranceProvider = generate();
        template.insert(insuranceProvider).subscribe();
        return insuranceProvider;
    }

}
