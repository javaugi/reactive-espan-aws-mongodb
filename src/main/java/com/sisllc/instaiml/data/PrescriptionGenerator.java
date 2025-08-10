/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.sisllc.instaiml.data;

import com.sisllc.instaiml.model.Prescription;
import java.util.UUID;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.mongodb.core.ReactiveMongoTemplate;

@Slf4j
public class PrescriptionGenerator extends DataGeneratorBase {
    
    public static Prescription generate(String patientId, String physicianId, String medicationId, String pharmacyId) {
        Prescription prescription = Prescription.builder()
            .id(UUID.randomUUID().toString())
            .patientId(patientId)
            .physicianId(physicianId)
            .medicationId(medicationId)
            .pharmacyId(pharmacyId)
            .quantity(NET_FAKER.number().numberBetween(1, 30))
            .refills(NET_FAKER.number().numberBetween(1, 4))
            .status(NET_FAKER.options().option("active", "expired", "filled", "canelled"))
            .prescriptionDate(getInstant(100, 300))
            .fillDate(getInstant(20, 50))
            .createdDate(getInstant(100, 300))
            .updatedDate(getInstant(30, 100))
            .build();
        
        return prescription;
    }    
    
    public static Prescription generate(ReactiveMongoTemplate template, String patientId, String physicianId, String medicationId, String pharmacyId) {
        Prescription prescription = generate(patientId, physicianId, medicationId, pharmacyId);
        template.insert(prescription).subscribe();
        return prescription;
    }
}
