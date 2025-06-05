package com.josef.spring_jwt_authentication.services;

import com.josef.spring_jwt_authentication.auth.JwtService;
import com.josef.spring_jwt_authentication.dtos.*;
import com.josef.spring_jwt_authentication.models.UserModel;
import com.josef.spring_jwt_authentication.repositories.TokenRepository;
import com.josef.spring_jwt_authentication.repositories.UserRepository;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;


@Service
public class UserServiceImpl implements UserServiceInterface{
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;
    private final TokenRepository tokenRepository;

    public UserServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtService jwtService, AuthenticationManager authenticationManager, TokenRepository tokenRepository) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.authenticationManager = authenticationManager;
        this.tokenRepository = tokenRepository;
    }

    @Override
    public LoginResponseDTO login(LoginRequestDTO loginRequestDTO) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequestDTO.getUsername(), loginRequestDTO.getPassword())
        );

        UserModel user = userRepository.findByUsername(loginRequestDTO.getUsername())
                .orElseThrow(()-> new UsernameNotFoundException("Username not found"));

        String accessToken = jwtService.generateToken(user, 1000 * 60 * 15);
        String refreshToken = jwtService.generateToken(user, 1000L * 60 * 60 * 24 * 7);

        jwtService.saveToken(user, accessToken);

        return new LoginResponseDTO(accessToken, refreshToken);
    }

    @Override
    public UserDTO register(UserDTO userDTO) {
        UserModel newUserModel = UserModel.fromUserDTO_toUserModel(userDTO);
        newUserModel.setPassword(passwordEncoder.encode(userDTO.getPassword()));
        newUserModel.setRole("ROLE_USER");
        userRepository.save(newUserModel);

        return UserDTO.fromUserModel_toUserDTO(newUserModel);
    }

    @Override
    public UserDTO getUser(Long id){
        UserModel userModel = userRepository.findById(id).orElseThrow(()-> new RuntimeException("User not found"));
        return UserDTO.fromUserModel_toUserDTO(userModel);
    };

    @Override
    public List<UserDTO> getAllUsers(){
       List<UserModel> userModels= userRepository.findAll();
        return userModels.stream().map(UserDTO::fromUserModel_toUserDTO).collect(Collectors.toList());
    }

    @Override
    public UserDTO resetPassword(Long id, ResetPasswordRequestDTO resetPasswordRequestDTO) {
        UserModel updatingUserModel = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
        updatingUserModel.setUsername(resetPasswordRequestDTO.getUsername());
        updatingUserModel.setPassword(resetPasswordRequestDTO.getNewPassword());
        userRepository.save(updatingUserModel);
        return UserDTO.fromUserModel_toUserDTO(updatingUserModel);
    }

    @Override
    public ResponseEntity<String> refreshToken(HttpServletRequest request) {
        String authHeader = request.getHeader("Authorization");
        if (authHeader == null || !authHeader.startsWith("Bearer "))
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Missing token");

        String refreshToken = authHeader.substring(7);
        String username = jwtService.extractUsername(refreshToken);

        UserModel userModel = userRepository.findByUsername(username).orElseThrow();
        if (!jwtService.isTokenValid(refreshToken, userModel)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid refresh token");
        }

        String accessToken = jwtService.generateAccessToken(userModel, 1000 * 60 * 15); // 15 mins
        jwtService.revokeUserTokens(userModel);
        jwtService.saveToken(userModel, accessToken);
        return ResponseEntity.ok(accessToken);
    }

    @Override
    public void deleteUser(Long id){
            userRepository.deleteById(id);
    }

    @Override
    public void logout(String header) {
        String token = header.substring(7);
        tokenRepository.findByToken(token).ifPresent(t -> {
            t.setRevoked(true);
            t.setExpired(true);
            tokenRepository.save(t);
        });
    }
}
