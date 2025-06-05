package com.josef.spring_jwt_authentication.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.josef.spring_jwt_authentication.models.UserModel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserDTO {
    @JsonProperty("first_name")
    private String firstName;
    @JsonProperty("last_name")
    private String lastName;
    @JsonProperty("username")
    private String username;
    @JsonProperty("password")
    private String password;
    @JsonProperty("role")
    private String role;

    public UserDTO(UserModel userModel) {
        this.firstName = userModel.getFirstName();
        this.lastName = userModel.getLastName();
        this.username = userModel.getUsername();
        this.password = userModel.getPassword();
        this.role = userModel.getRole();
    }

    public static UserDTO fromUserModel_toUserDTO(UserModel userModel){
        return new UserDTO(userModel);
    }
}
