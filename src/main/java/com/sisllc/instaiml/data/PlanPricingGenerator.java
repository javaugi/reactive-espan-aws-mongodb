/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.sisllc.instaiml.data;

import com.sisllc.instaiml.model.PlanPricing;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.UUID;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.mongodb.core.ReactiveMongoTemplate;

@Slf4j
public class PlanPricingGenerator extends DataGeneratorBase {
   
    public static PlanPricing generate(String insurancePlanId) {
        PlanPricing planPricing = PlanPricing.builder()
            .id(UUID.randomUUID().toString())
            .insurancePlanId(insurancePlanId)
            .pricingType(NET_FAKER.options().option("premium", "deductible", "copay", "coinsurance", "adjustment"))
            .basePremium(new BigDecimal(NET_FAKER.number().numberBetween(1000, 9000)).setScale(2, RoundingMode.UP))
            .tobaccoSurcharge(new BigDecimal(NET_FAKER.number().numberBetween(10, 30)).setScale(2, RoundingMode.UP))
            .familyCoverageAdjustment(new BigDecimal(NET_FAKER.number().numberBetween(10, 30)).setScale(2, RoundingMode.UP).negate())
            .miscAdjustment(new BigDecimal(NET_FAKER.number().numberBetween(0, 20)).setScale(2, RoundingMode.UP).negate())
            .ageBracket(generateAgeGroupBracket())
            .coverageLevel(NET_FAKER.options().option("Bronze", "Silver", "Gold", "Platinum", "Catastrophic"))
            .effectiveDate(getInstant(100, 300))
            .expirationDate(getInstant(30, 100))
            .build();
        
        return planPricing;
    }    

    public static PlanPricing generate(ReactiveMongoTemplate template, String insurancePlanId) {
        PlanPricing planPricing = generate(insurancePlanId);
        
        template.insert(planPricing).subscribe();
        return planPricing;
    }    
}
