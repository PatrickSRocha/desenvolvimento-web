package com.patrick.desenvolvimento_web.dao;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import com.patrick.desenvolvimento_web.entity.ProductEntity;
import com.patrick.desenvolvimento_web.exception.NotFoundException;
import com.patrick.desenvolvimento_web.repository.ProductRepository;

@Repository
public class ProductDao {
    
    private final ProductRepository productRepository;

    public ProductDao(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public ProductEntity findProductById(UUID productId) {
        return productRepository.findById(productId)
            .orElseThrow(() -> new NotFoundException("Produto não encontrado."));
    }

    public Page<ProductEntity> findAllProducts(Pageable pageable) {
        return productRepository.findAll(pageable);
    }

    public boolean existsProductById(UUID productId) {
        return productRepository.existsById(productId);
    }

    public boolean existsProductByName(String name) {
       return productRepository.existsByName(name);
    }

    public void saveProduct(ProductEntity product) {
        productRepository.save(product);
    }

    public void deleteProduct(UUID productId) {
        productRepository.deleteById(productId);
    }
}
