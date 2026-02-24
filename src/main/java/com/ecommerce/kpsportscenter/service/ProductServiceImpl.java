
package com.ecommerce.kpsportscenter.service;

import com.ecommerce.kpsportscenter.entity.Product;
import com.ecommerce.kpsportscenter.model.ProductResponse;
import com.ecommerce.kpsportscenter.repository.ProductRepository;
import java.util.List;

/**
 *
 * @author Karuna
 */
public class ProductServiceImpl implements ProductService{
    
    private final ProductRepository productRepository;
    
    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public ProductResponse getProductById(Integer productId) {
        Product product = productRepository.findById(productId).orElseThrow();
        return ProductResponse.builder().id(product.getId()).name(product.getName()).build();
    }

    @Override
    public List<ProductResponse> getProducts() {
       List<Product> products = productRepository.findAll();
       return products.stream().map(this::mapToProductResponse).toList();
    }
    
    private ProductResponse mapToProductResponse(Product product) {
        return ProductResponse.builder().id(product.getId())
                               .name(product.getName())
                               .pictureUrl(product.getPictureUrl())
                               .price(product.getPrice())
                               .description(product.getDescription())
                               .productBrand(product.getBrand().getName())
                               .productType(product.getType().getName()).build();
    }
}
