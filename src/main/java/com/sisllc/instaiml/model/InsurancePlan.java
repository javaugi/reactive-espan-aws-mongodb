/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.sisllc.instaiml.model;

import java.time.Instant;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Builder(toBuilder = true)
@AllArgsConstructor
@Document(collection = "insurancePlans")
public class InsurancePlan {
    @Id 
    private String id;
        
    private String insuranceCompanyId;
        
    private String planName;

    private String planType;

    private String networkType;

    private String tierLevel;

    private boolean active;

    private Instant effectiveDate;

    private Instant expirationDate;

    private Instant createdDate;

    private Instant updatedDate;
}
