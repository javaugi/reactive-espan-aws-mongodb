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
@Document(collection = "drugInventories")
public class DrugInventory {
    @Id 
    private String id;
        
    private String pharmacyId;

    private String medicationId;
    
    private Integer quantity;

    private Integer reorderThreshold;
    
    private Instant createdDate;

    private Instant updatedDate;
}
