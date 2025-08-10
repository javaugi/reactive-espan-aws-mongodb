/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.sisllc.instaiml.data;

import com.sisllc.instaiml.model.InsuranceCompany;
import java.math.BigDecimal;
import java.util.UUID;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.mongodb.core.ReactiveMongoTemplate;

@Slf4j
public class InsuranceCompanyGenerator extends DataGeneratorBase {

    public static InsuranceCompany generate() {
        InsuranceCompany insuranceCompany = InsuranceCompany.builder()
            .id(UUID.randomUUID().toString())
            .companyCode("CC-" + NET_FAKER.number().digits(6))
            .companyName(NET_FAKER.company().name())
            .stateLicenses("LIC-" + NET_FAKER.number().digits(6))
            .financialRating("RATE-" + NET_FAKER.finance())
            .contactInfo(NET_FAKER.address().fullAddress())
            .marketShare(new BigDecimal(NET_FAKER.number().randomDouble(2, 0, 1)))
            .build();
        
        return insuranceCompany;
    }    
    
    public static InsuranceCompany generate(ReactiveMongoTemplate template) {
        InsuranceCompany insuranceCompany = generate();
        template.insert(insuranceCompany).subscribe();
        return insuranceCompany;
    }
}
