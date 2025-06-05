package com.josef.spring_jwt_authentication.repositories;

import com.josef.spring_jwt_authentication.models.TokenModel;
import com.josef.spring_jwt_authentication.models.UserModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TokenRepository extends JpaRepository<TokenModel, Long> {
    Optional<TokenModel> findByToken(String token);
    List<TokenModel> findAllByUserModelAndExpiredIsFalseAndRevokedIsFalse(UserModel userModel);
}

