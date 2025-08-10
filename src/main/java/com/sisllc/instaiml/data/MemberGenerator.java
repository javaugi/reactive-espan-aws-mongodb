/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.sisllc.instaiml.data;

import com.sisllc.instaiml.model.Member;
import java.util.UUID;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.mongodb.core.ReactiveMongoTemplate;

@Slf4j
public class MemberGenerator extends DataGeneratorBase {

    public static Member generate(String insurancePlanId) {
        Member member = Member.builder()
            .id(UUID.randomUUID().toString())
            .insurancePlanId(insurancePlanId)
            .name(NET_FAKER.name().fullName())
            .gender(NET_FAKER.demographic().sex())
            .tobaccoUser(NET_FAKER.bool().bool())
            .birthDate(getInstant(20000, 10000))
            .enrollmentDate(getInstant(100, 300))
            .terminationDate(getInstant(30, 100))
            .build();
        
        return member;
    }    
    
    public static Member generate(ReactiveMongoTemplate template, String insurancePlanId) {
        Member member = generate(insurancePlanId);
        template.insert(member).subscribe();
        return member;
    }

}
