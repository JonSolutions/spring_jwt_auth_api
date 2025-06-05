package com.josef.spring_jwt_authentication.models;

import jakarta.persistence.*;
import lombok.Data;
import org.springframework.security.core.userdetails.User;

@Entity
@Data
@Table(name = "Token")
public class TokenModel {
    @Id
    @GeneratedValue
    private Long id;
    private String token;
    private boolean revoked;
    private boolean expired;

    @ManyToOne
    private UserModel userModel;
}

