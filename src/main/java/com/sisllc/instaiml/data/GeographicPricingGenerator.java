/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.sisllc.instaiml.data;

import com.sisllc.instaiml.model.GeographicPricing;
import java.math.BigDecimal;
import java.util.UUID;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.mongodb.core.ReactiveMongoTemplate;

@Slf4j
public class GeographicPricingGenerator extends DataGeneratorBase {

    public static GeographicPricing generate(String insurancePlanId) {
        String state = getStateAbbr();
        String zipCode = getZipCodeByStateAbbr(state);
        
        GeographicPricing geographicPricing = GeographicPricing.builder()
            .id(UUID.randomUUID().toString())
            .insurancePlanId(insurancePlanId)
            .zipCode(zipCode)
            .stateAbbr(state)
            .adjustmentFactor(new BigDecimal(NET_FAKER.number().randomDouble(2, 1, 5)))
            .ratingArea(NET_FAKER.number().numberBetween(1, 5))
            .effectiveDate(getInstant(20, 50))
            .expirationDate(getInstant(50, 200))
            .build();
        
        return geographicPricing;
    }   
       
    public static GeographicPricing generate(ReactiveMongoTemplate template, String insurancePlanId) {
        GeographicPricing geographicPricing = generate(insurancePlanId);
        template.insert(geographicPricing).subscribe();
        return geographicPricing;
    }
}
