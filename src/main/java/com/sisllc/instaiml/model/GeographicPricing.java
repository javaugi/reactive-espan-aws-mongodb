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
@Document(collection = "geographicPricings")
public class GeographicPricing {
    @Id 
    private String id;
    
    private String insurancePlanId;
        
    private String zipCode;

    private String stateAbbr;
    
    private BigDecimal adjustmentFactor;
    
    private int ratingArea;

    private Instant effectiveDate;

    private Instant expirationDate;

}
