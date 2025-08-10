package com.sisllc.instaiml.model;

import jakarta.persistence.Id;
import java.time.Instant;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.security.crypto.password.PasswordEncoder;
import reactor.core.publisher.Mono;

@Data
@AllArgsConstructor
@Builder(toBuilder = true)
@Document(collection = "users") // MongoDB collection name
public class User {

    @Id
    private String id;

    private String name;
    private String username;

    private String password;
    private String roles;

    private String email;
    private String phone;

    private String firstName;

    private String lastName;

    private int age;

    private String city;

    private Instant createdDate;

    private Instant updatedDate;

    // ===== REACTIVE PASSWORD HANDLING =====
    public static Mono<User> withHashedPassword(User user, PasswordEncoder encoder) {
        return Mono.just(user)
            .map(u -> {
                u.setPassword(encoder.encode(u.getPassword()));
                return u;
            });
    }

    // ===== REACTIVE PASSWORD HANDLING =====
    public static Mono<User> withHashedPassword(User user, String hashedPassword) {
        return Mono.just(user)
            .map(u -> {
                u.setPassword(hashedPassword);
                return u;
            });
    }

    // Password verification
    public Mono<Boolean> verifyPassword(String rawPassword, PasswordEncoder encoder) {
        return Mono.just(encoder.matches(rawPassword, this.password));
    }
}
