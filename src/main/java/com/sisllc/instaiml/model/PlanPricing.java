/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.sisllc.instaiml.model;

import java.math.BigDecimal;
import java.time.Instant;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Builder(toBuilder = true)
@AllArgsConstructor
@Document(collection= "planPricings")
public class PlanPricing {
    @Id 
    private String id;
    
    private String insurancePlanId;
        
    private String pricingType; //(e.g. premium, deductible),
    
    private BigDecimal basePremium;
    
    private BigDecimal tobaccoSurcharge;
    
    private BigDecimal familyCoverageAdjustment;
    
    private BigDecimal miscAdjustment;
    
    private String ageBracket;

    private String coverageLevel;
    
    private Instant effectiveDate;

    private Instant expirationDate;

}
