package com.josef.spring_jwt_authentication.repositories;

import com.josef.spring_jwt_authentication.models.UserModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<UserModel, Long> {
    boolean existsByUsername(String username);
    Optional<UserModel> findByUsername(String username);
}
