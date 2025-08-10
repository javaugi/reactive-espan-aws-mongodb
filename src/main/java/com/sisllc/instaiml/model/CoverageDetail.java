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
@Document(collection = "coverageDetails")
public class CoverageDetail {
    @Id 
    private String id;
    
    private String insurancePlanId;
    
    private BigDecimal deductibleIndividual;

    private BigDecimal deductibleFamily;

    private BigDecimal oopMaxIndividual;

    private BigDecimal oopMaxFamily;

    private BigDecimal primaryCareCopay;

    private BigDecimal specialistCopay;

    private BigDecimal erCopay;

    private BigDecimal prescriptionTier1;

    private BigDecimal prescriptionTier2;

    private BigDecimal prescriptionTier3;
    
    private Instant effectiveDate;

    private Instant expirationDate;
}
