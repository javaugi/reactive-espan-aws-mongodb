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
@AllArgsConstructor
@Builder(toBuilder = true)
@Document(collection = "claimsData")
public class ClaimsData {
    @Id 
    private String id;
    
    private String insurancePlanId;
    
    private String memberId;
    
    private String providerId;
    
    private BigDecimal billedAmount;
    
    private BigDecimal allowedAmount;
    
    private BigDecimal paidAmount;
    
    private String diagnosisCodes;
    
    private String procedureCodes;
    
    private String claimStatus;
    
    private Instant serviceDate;
    
    private Instant claimDate;
    
    private Instant createdDate;

    private Instant updatedDate;
}
