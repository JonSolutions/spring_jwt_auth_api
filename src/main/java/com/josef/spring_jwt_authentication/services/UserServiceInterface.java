package com.josef.spring_jwt_authentication.services;

import com.josef.spring_jwt_authentication.dtos.LoginResponseDTO;
import com.josef.spring_jwt_authentication.dtos.LoginRequestDTO;
import com.josef.spring_jwt_authentication.dtos.ResetPasswordRequestDTO;
import com.josef.spring_jwt_authentication.dtos.UserDTO;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface UserServiceInterface {
    public LoginResponseDTO login(LoginRequestDTO loginRequestDTO);
    public UserDTO register(UserDTO userDTO);
    public UserDTO resetPassword(Long id, ResetPasswordRequestDTO resetPasswordRequestDTO);
    public ResponseEntity<String> refreshToken(HttpServletRequest request);
    public UserDTO getUser(Long id);
    public List<UserDTO> getAllUsers();
    public void deleteUser(Long id);
    public void logout(String header);
}
