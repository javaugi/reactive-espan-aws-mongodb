/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.sisllc.instaiml.data;

import com.sisllc.instaiml.model.User;
import java.util.UUID;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.mongodb.core.ReactiveMongoTemplate;
import org.springframework.security.crypto.password.PasswordEncoder;
import static com.sisllc.instaiml.data.DataGeneratorBase.NET_FAKER;

@Slf4j
public class UserGenerator extends DataGeneratorBase {
    
    public static User generate(String username, PasswordEncoder passwordEncoder) {
        String firstName = NET_FAKER.name().firstName();
        String lastName = NET_FAKER.name().lastName();
        User user = User.builder()
            .id(UUID.randomUUID().toString())
            .name(firstName + " " + lastName)
            .username(username)
            .password(passwordEncoder.encode(username))
            .roles("ROLE_USER,ROLE_ADMIN")
            .email(NET_FAKER.internet().emailAddress())
            .phone(NET_FAKER.phoneNumber().phoneNumber())
            .firstName(firstName)
            .lastName(lastName)
            .age(NET_FAKER.number().numberBetween(18, 70))
            .city(NET_FAKER.address().city())
            .createdDate(getInstant(100, 300))
            .updatedDate(getInstant(30, 100))
            .build();
        
        return user;
    }
    
    public static User generate(ReactiveMongoTemplate template, String username, PasswordEncoder passwordEncoder) {
        User user = generate(username, passwordEncoder);
        template.insert(user).subscribe();
        return user;
    }
    
}
