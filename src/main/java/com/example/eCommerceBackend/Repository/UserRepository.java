package com.example.eCommerceBackend.Repository;

import com.example.eCommerceBackend.Model.User;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserRepository extends MongoRepository<User, String> {
}
