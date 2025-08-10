/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.sisllc.instaiml.data;

import static com.sisllc.instaiml.data.DataGeneratorBase.NET_FAKER;
import com.sisllc.instaiml.model.ClaimsData;
import java.math.BigDecimal;
import java.util.UUID;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.mongodb.core.ReactiveMongoTemplate;

@Slf4j
public class ClaimsDataGenerator extends DataGeneratorBase {

    public static ClaimsData generate(String memberId, String providerId, String insurancePlanId) {
        ClaimsData claimsData = ClaimsData.builder()
            .id(UUID.randomUUID().toString())
            .memberId(memberId)
            .providerId(providerId)
            .insurancePlanId(insurancePlanId)
            .billedAmount(new BigDecimal(NET_FAKER.number().randomDouble(2, 10, 3000)))
            .allowedAmount(new BigDecimal(NET_FAKER.number().randomDouble(2, 10, 3000)))
            .paidAmount(new BigDecimal(NET_FAKER.number().randomDouble(2, 10, 3000)))
            .diagnosisCodes(NET_FAKER.medical().diseaseName())
            .procedureCodes(NET_FAKER.medical().diseaseName())
            .claimStatus(NET_FAKER.options().option("SUBMITTED", "RE-SUBMITTED", "PROCESSED", "IN-PROGRESS", "PENDING", "REJECTED", "PAID"))
            .serviceDate(getInstant(20, 50))
            .claimDate(getInstant(5, 20))
            .createdDate(getInstant(100, 300))
            .updatedDate(getInstant(30, 100))
            .build();
        
        return claimsData;
    }    
       
    public static ClaimsData generate(ReactiveMongoTemplate template, String memberId, String providerId, String insurancePlanId) {
        ClaimsData claimsData = generate(memberId, providerId, insurancePlanId);
        
        template.insert(claimsData).subscribe();
        return claimsData;
    }    
}
