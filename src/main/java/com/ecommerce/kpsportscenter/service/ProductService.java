package com.ecommerce.kpsportscenter.service;

import com.ecommerce.kpsportscenter.model.ProductResponse;
import java.util.List;

/**
 *
 * @author Karuna
 */
public interface ProductService {
    ProductResponse getProductById(Integer productId);
    List<ProductResponse> getProducts();
}
