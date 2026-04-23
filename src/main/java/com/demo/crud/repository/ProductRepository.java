package com.demo.crud.repository;

import com.demo.crud.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repositório JPA para a entidade Product.
 */
@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    /**
     * Busca produtos pelo nome (case-insensitive, busca parcial).
     */
    List<Product> findByNameContainingIgnoreCase(String name);

    /**
     * Busca produtos com estoque menor ou igual ao valor informado.
     * Útil para alertas de reposição.
     */
    @Query("SELECT p FROM Product p WHERE p.stock <= :threshold ORDER BY p.stock ASC")
    List<Product> findLowStock(@Param("threshold") Integer threshold);
}