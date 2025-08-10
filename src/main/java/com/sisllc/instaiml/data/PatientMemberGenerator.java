/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.sisllc.instaiml.data;

import com.sisllc.instaiml.model.PatientMember;
import java.util.UUID;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.mongodb.core.ReactiveMongoTemplate;

@Slf4j
public class PatientMemberGenerator extends DataGeneratorBase {

    public static PatientMember generate(String patientId, String memberId) {
        PatientMember patientMember = PatientMember.builder()
            .id(UUID.randomUUID().toString())
            .patientId(patientId)
            .memberId(memberId)
            .build();
        
        return patientMember;
    }

    public static PatientMember generate(ReactiveMongoTemplate template, String patientId, String memberId) {
        PatientMember patientMember = generate(patientId, memberId);

        template.insert(patientMember).subscribe();
        return patientMember;
    }

}
