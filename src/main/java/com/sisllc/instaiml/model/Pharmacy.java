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
@Document(collection= "pharmacies")
public class Pharmacy {
    @Id
    private String id;

    private String pharmacyCode;
    private String name;
    
    private String email;
    private String phone;
    private String address;
    
    private Instant createdDate;

    private Instant updatedDate;      
}