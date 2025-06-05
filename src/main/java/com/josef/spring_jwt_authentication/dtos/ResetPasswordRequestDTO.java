package com.josef.spring_jwt_authentication.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class ResetPasswordRequestDTO {
    @JsonProperty("username")
    private String username;
    @JsonProperty("new_password")
    private String newPassword;
}
