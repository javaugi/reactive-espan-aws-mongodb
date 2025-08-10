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
@Document(collection= "prescriptions")
public class Prescription {
    @Id
    private String id;

    private String patientId;

    private String physicianId;

    private String medicationId;

    private String pharmacyId;

    private Integer quantity;
    private Integer refills;
    private String status; // (string, e.g., "active", "filled", "cancelled")    

    private Instant fillDate;

    private Instant prescriptionDate;
    
    private Instant createdDate;

    private Instant updatedDate;

}
