package com.example.eCommerceBackend.Repository;

import com.example.eCommerceBackend.Model.Order;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface OrderRepository extends MongoRepository<Order, String> {
}
