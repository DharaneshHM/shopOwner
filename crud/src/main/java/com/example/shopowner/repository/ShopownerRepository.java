package com.example.shopowner.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.shopowner.entity.Shopowner;

/**
 * Repository interface for Shopowner entity.
 * Extending JpaRepository gives us built-in CRUD methods
 * (save, findAll, findById, deleteById, etc.) without writing any
 * implementation code - Spring Data JPA generates it at runtime.
 */
@Repository
public interface ShopownerRepository extends JpaRepository<Shopowner, Long> {
    // No additional custom queries needed for this basic CRUD project.
    // Custom query methods can be added here in the future if required,
    // e.g. List<Shopowner> findByName(String name);
}
