package com.example.eCommerceBackend.Repository;

import com.example.eCommerceBackend.Model.CartItem;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface CartRepository extends MongoRepository<CartItem, String> {
    List<CartItem> findByUserId(String userId);
}
