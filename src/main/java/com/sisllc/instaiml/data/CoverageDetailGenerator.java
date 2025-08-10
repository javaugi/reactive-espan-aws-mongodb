/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.sisllc.instaiml.data;

import com.sisllc.instaiml.model.CoverageDetail;
import java.math.BigDecimal;
import java.util.UUID;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.mongodb.core.ReactiveMongoTemplate;

@Slf4j
public class CoverageDetailGenerator extends DataGeneratorBase {

    public static CoverageDetail generate(String insurancePlanId) {
        CoverageDetail coverageDetail = CoverageDetail.builder()
            .id(UUID.randomUUID().toString())
            .insurancePlanId(insurancePlanId)
            .deductibleIndividual(new BigDecimal(NET_FAKER.number().randomDouble(2, 500, 1200)))
            .deductibleFamily(new BigDecimal(NET_FAKER.number().randomDouble(2, 1500, 2500)))
            .oopMaxIndividual(new BigDecimal(NET_FAKER.number().randomDouble(2, 2000, 2500)))
            .oopMaxFamily(new BigDecimal(NET_FAKER.number().randomDouble(2, 4000, 6000)))
            .primaryCareCopay(new BigDecimal(NET_FAKER.number().randomDouble(2, 10, 30)))
            .specialistCopay(new BigDecimal(NET_FAKER.number().randomDouble(2, 80, 200)))
            .erCopay(new BigDecimal(NET_FAKER.number().randomDouble(2, 200, 500)))
            .prescriptionTier1(new BigDecimal(NET_FAKER.number().randomDouble(2, 10, 20)))
            .prescriptionTier2(new BigDecimal(NET_FAKER.number().randomDouble(2, 20, 30)))
            .prescriptionTier3(new BigDecimal(NET_FAKER.number().randomDouble(2, 30, 50)))
            .effectiveDate(getInstant(30, 300))
            .effectiveDate(getInstant(30, 300))
            .build();
        
        return coverageDetail;
    }    

    public static CoverageDetail generate(ReactiveMongoTemplate template, String insurancePlanId) {
        CoverageDetail coverageDetail = generate(insurancePlanId);
        
        template.insert(coverageDetail).subscribe();
        return coverageDetail;
    }
}
