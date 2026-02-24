package com.ecommerce.kpsportscenter.repository;

import com.ecommerce.kpsportscenter.entity.Type;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 *
 * @author Karuna
 * 
 */
@Repository
public interface TypeRepository extends JpaRepository<Type, Integer>{
    
}
