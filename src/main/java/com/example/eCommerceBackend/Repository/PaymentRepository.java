package com.example.eCommerceBackend.Repository;

import com.example.eCommerceBackend.Model.Payment;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface PaymentRepository extends MongoRepository<Payment, String> {
}
