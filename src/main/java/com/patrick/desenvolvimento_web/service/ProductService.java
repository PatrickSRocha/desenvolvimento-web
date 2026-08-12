package com.patrick.desenvolvimento_web.service;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.patrick.desenvolvimento_web.dao.ProductDao;
import com.patrick.desenvolvimento_web.dto.request.AddProductRequest;
import com.patrick.desenvolvimento_web.dto.request.ProductRequest;
import com.patrick.desenvolvimento_web.dto.request.RemoveProductRequest;
import com.patrick.desenvolvimento_web.dto.request.UpdateNameProductRequest;
import com.patrick.desenvolvimento_web.dto.request.UpdatePriceProductRequest;
import com.patrick.desenvolvimento_web.dto.response.ProductPageableResponse;
import com.patrick.desenvolvimento_web.dto.response.ProductResponse;
import com.patrick.desenvolvimento_web.entity.ProductEntity;
import com.patrick.desenvolvimento_web.enums.FieldProductEnum;
import com.patrick.desenvolvimento_web.enums.SortEnum;
import com.patrick.desenvolvimento_web.factory.PageableFactory;
import com.patrick.desenvolvimento_web.mapper.PageableMapper;
import com.patrick.desenvolvimento_web.mapper.ProductMapper;
import com.patrick.desenvolvimento_web.validation.ApplicationValidations;

@Service
@Transactional
public class ProductService {

    private final ProductDao productDao;
    private final ProductMapper productMapper;
    private final PageableMapper pageableMapper;
    private final ApplicationValidations applicationValidations;
    private final PageableFactory pageableFactory;
    
    public ProductService(
        ProductDao productDao, ProductMapper productMapper, 
        PageableMapper pageableMapper, ApplicationValidations applicationValidations, 
        PageableFactory pageableFactory) {
        this.productDao = productDao;
        this.productMapper = productMapper;
        this.pageableMapper = pageableMapper;
        this.applicationValidations = applicationValidations;
        this.pageableFactory = pageableFactory;
    }

    @Transactional(readOnly = true)
    public ProductPageableResponse pageableProduct(int page, int size, SortEnum sort, FieldProductEnum field) {
        applicationValidations.checkPage(page);
        applicationValidations.checkSize(size);
        Pageable pageable = pageableFactory.createProductPageable(page, size, sort, field);
        Page<ProductEntity> products = productDao.findAllProducts(pageable);
        return pageableMapper.productPageable(products, sort, field);
    }

    @Transactional(readOnly = true)
    public ProductResponse getProduct(UUID productId) {
        ProductEntity product = productDao.findProductById(productId);
        return productMapper.entityToResponse(product);
    }

    public ProductResponse createProduct(ProductRequest request) {
        boolean checkName = productDao.existsProductByName(request.name());
        applicationValidations.checkExistsName(checkName);
        ProductEntity product = productMapper.requestToEntity(request);
        productDao.saveProduct(product);
        return productMapper.entityToResponse(product);
    }

    public void changeName(UUID productId, UpdateNameProductRequest update) {
        boolean checkName = productDao.existsProductByName(update.updateName());
        applicationValidations.checkExistsName(checkName);
        ProductEntity product = productDao.findProductById(productId);
        product.setName(update.updateName());
        productDao.saveProduct(product);
    }

    public void changePrice(UUID productId, UpdatePriceProductRequest update) {
        ProductEntity product = productDao.findProductById(productId);
        product.setPrice(update.updatePrice());
        productDao.saveProduct(product);
    }

    public void addProduct(UUID productId, AddProductRequest add) {
        ProductEntity product = productDao.findProductById(productId);
        product.addQuantity(add.addQuantity());
        productDao.saveProduct(product);
    }

    public void removeProduct(UUID productId, RemoveProductRequest remove) {
        ProductEntity product = productDao.findProductById(productId);
        product.removeQuantity(remove.removeQuantity());
        productDao.saveProduct(product);
    }

    public void deleteProduct(UUID productId) {
        productDao.deleteProduct(productId);
    }
}
