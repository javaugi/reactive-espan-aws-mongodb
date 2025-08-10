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
@Document(collection= "members")
public class Member {
    @Id 
    private String id;
    
    private String insurancePlanId;
    
    private String name;
    private String gender;
    private String address;
    
    private boolean tobaccoUser;
    
    private Instant birthDate;

    private Instant enrollmentDate;

    private Instant terminationDate;

}
