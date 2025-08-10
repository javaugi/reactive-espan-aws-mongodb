/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.sisllc.instaiml.model;

import java.math.BigDecimal;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Builder(toBuilder = true)
@AllArgsConstructor
@Document(collection = "insuranceCompanies")
public class InsuranceCompany {
    @Id 
    private String id;
    
    private String companyCode;
    
    private String companyName;

    private String stateLicenses;

    private String financialRating;

    private String contactInfo;
    
    private BigDecimal marketShare;

}
