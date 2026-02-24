package com.ecommerce.kpsportscenter.repository;

import com.ecommerce.kpsportscenter.entity.Brand;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 *
 * @author Karuna
 */
@Repository
public interface BrandRepository extends JpaRepository<Brand, Integer>{
    
}
