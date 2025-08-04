package com.tbe.mongo_user_service.domain.repositories;

import com.tbe.mongo_user_service.domain.models.User;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserRepository extends MongoRepository<User, String> {
    boolean existsByEmail(String email);
}
