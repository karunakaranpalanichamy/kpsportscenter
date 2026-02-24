package com.ecommerce.kpsportscenter.repository;

import com.ecommerce.kpsportscenter.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 *
 * @author charu
 */
@Repository
public interface ProductRepository extends JpaRepository<Product, Integer>{
    
}
