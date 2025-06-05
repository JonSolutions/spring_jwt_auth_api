package com.josef.spring_jwt_authentication.controllers;

import com.josef.spring_jwt_authentication.auth.JwtService;
import com.josef.spring_jwt_authentication.dtos.LoginRequestDTO;
import com.josef.spring_jwt_authentication.dtos.LoginResponseDTO;
import com.josef.spring_jwt_authentication.dtos.ResetPasswordRequestDTO;
import com.josef.spring_jwt_authentication.dtos.UserDTO;
import com.josef.spring_jwt_authentication.models.UserModel;
import com.josef.spring_jwt_authentication.repositories.TokenRepository;
import com.josef.spring_jwt_authentication.repositories.UserRepository;
import com.josef.spring_jwt_authentication.services.UserServiceImpl;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.userdetails.User;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/")
public class UserController {
    private final UserServiceImpl userService;
    private final UserRepository userRepository;
    private final JwtService jwtService;
    private final TokenRepository tokenRepository;

    public UserController(UserServiceImpl userService, UserRepository userRepository, JwtService jwtService, TokenRepository tokenRepository) {
        this.userService = userService;
        this.userRepository = userRepository;
        this.jwtService = jwtService;
        this.tokenRepository = tokenRepository;
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/admin/data")
    public ResponseEntity<?> adminOnly() {
        return ResponseEntity.ok("Secured admin data");
    }


    @PostMapping("auth/login")
    public ResponseEntity<LoginResponseDTO> login(@RequestBody LoginRequestDTO loginRequestDTO){
        return ResponseEntity.ok(userService.login(loginRequestDTO));
    }

    @PostMapping("auth/register")
    public ResponseEntity<UserDTO> register(@RequestBody UserDTO userDTO){
        return ResponseEntity.ok(userService.register(userDTO));
    }

    @GetMapping("auth/user/{id}")
    public ResponseEntity<UserDTO> getUser(@PathVariable Long id){
        return ResponseEntity.ok(userService.getUser(id));
    }

    @GetMapping("auth/users")
    public ResponseEntity<List<UserDTO>> getAllUsers(){
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @PutMapping("auth/reset-password/{id}")
    public ResponseEntity<UserDTO> resetPassword(@PathVariable Long id, @RequestBody ResetPasswordRequestDTO resetPasswordRequestDTO){
        return ResponseEntity.ok(userService.resetPassword(id, resetPasswordRequestDTO));
    }

    @DeleteMapping("auth/user/delete/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id){
        if(userRepository.existsById(id)){
            userService.deleteUser(id);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/refresh")
    public ResponseEntity<?> refreshToken(HttpServletRequest request) {
        return userService.refreshToken(request);
    }

    @PostMapping("/logout")
    public ResponseEntity<?> logout(@RequestHeader("Authorization") String header) {
        userService.logout(header);
        return ResponseEntity.ok("Logged out");
    }

    @GetMapping("validate")
    public ResponseEntity<String> validate(){
        return ResponseEntity.ok("Token Is Valid");
    }
}
