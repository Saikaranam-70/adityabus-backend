package com.aditya.bustracking.Repository;

import com.aditya.bustracking.Model.User;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UserRepository extends MongoRepository<User, String> {
    Optional<User> findByUsername(String username);
//    Boolean existsByEmail(String email);
    Boolean existsByUsername(String username);

    Optional<User> findByPhoneNumber(String email);

    boolean existsByPhoneNumber(String email);
}