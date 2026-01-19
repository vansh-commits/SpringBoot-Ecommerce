package com.example.eCommerceBackend.Repository;

import com.example.eCommerceBackend.Model.Product;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ProductRepository extends MongoRepository<Product, String> {
}
