/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.sisllc.instaiml.data;

import com.sisllc.instaiml.model.InsurancePlan;
import java.util.UUID;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.mongodb.core.ReactiveMongoTemplate;

@Slf4j
public class InsurancePlanGenerator extends DataGeneratorBase {

    public static InsurancePlan generate(String insuranceCompanyId) {
        InsurancePlan insurancePlan = InsurancePlan.builder()
            .id(UUID.randomUUID().toString())
            .insuranceCompanyId(insuranceCompanyId)
            .planName("PLAN-NAME-" + NET_FAKER.number().digits(6))
            .planType(NET_FAKER.options().option("HMO", "PPO", "EPO", "POS", "HDHP"))
            .networkType(NET_FAKER.options().option("In-Network", "Out-of-Network"))
            .tierLevel(NET_FAKER.options().option("Bronze", "Silver", "Gold", "Platinum", "Catastrophic"))
            .active(NET_FAKER.bool().bool())
            .effectiveDate(getInstant(100, 300))
            .expirationDate(getInstant(30, 100))
            .createdDate(getInstant(100, 300))
            .updatedDate(getInstant(30, 100))
            .build();
        
        return insurancePlan;
    }    
    
    public static InsurancePlan generate(ReactiveMongoTemplate template, String insuranceCompanyId) {
        InsurancePlan insurancePlan = generate(insuranceCompanyId);
        template.insert(insurancePlan).subscribe();
        return insurancePlan;
    }
}
