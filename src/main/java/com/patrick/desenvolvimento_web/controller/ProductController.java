package com.patrick.desenvolvimento_web.controller;

import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.patrick.desenvolvimento_web.dto.request.AddProductRequest;
import com.patrick.desenvolvimento_web.dto.request.ProductRequest;
import com.patrick.desenvolvimento_web.dto.request.RemoveProductRequest;
import com.patrick.desenvolvimento_web.dto.request.UpdateNameProductRequest;
import com.patrick.desenvolvimento_web.dto.request.UpdatePriceProductRequest;
import com.patrick.desenvolvimento_web.dto.response.ProductPageableResponse;
import com.patrick.desenvolvimento_web.dto.response.ProductResponse;
import com.patrick.desenvolvimento_web.enums.FieldProductEnum;
import com.patrick.desenvolvimento_web.enums.SortEnum;
import com.patrick.desenvolvimento_web.service.ProductService;

import jakarta.validation.Valid;

@RestController
@Validated
@RequestMapping(value="/products")
public class ProductController {
    
    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public ResponseEntity<ProductPageableResponse> pageableProduct(
        @RequestParam (defaultValue="0") int page,
        @RequestParam (defaultValue="10") int size,
        @RequestParam (defaultValue="desc") SortEnum sort,
        @RequestParam (defaultValue="name") FieldProductEnum field) {
        return ResponseEntity
            .ok(productService.pageableProduct(page, size, sort, field));
    }

    @GetMapping("/{productId}")
    public ResponseEntity<ProductResponse> getProduct(@PathVariable UUID productId) {
        return ResponseEntity
            .ok(productService.getProduct(productId));
    }

    @PostMapping()
    public ResponseEntity<ProductResponse> createProduct(@RequestBody @Valid ProductRequest product) {
        ProductResponse newProduct = productService.createProduct(product);
        return ResponseEntity
            .status(HttpStatus.CREATED)
            .header("LOCATION", "/products/" + newProduct.id())
            .body(newProduct);
    }

    @PatchMapping("/{productId}/name")
    public ResponseEntity<Void> changeName(@PathVariable UUID productId, @RequestBody @Valid UpdateNameProductRequest update) {
        productService.changeName(productId, update);
        return ResponseEntity
            .noContent()
            .build();
    }

    @PatchMapping("/{productId}/price")
    public ResponseEntity<Void> changePrice(@PathVariable UUID productId, @RequestBody @Valid UpdatePriceProductRequest update) {
        productService.changePrice(productId, update);
        return ResponseEntity
            .noContent()
            .build();
    }

    @PatchMapping("/{productId}/add")
    public ResponseEntity<Void> addProduct(@PathVariable UUID productId, @RequestBody @Valid AddProductRequest add) {
        productService.addProduct(productId, add);
        return ResponseEntity
            .noContent()
            .build();
    }

    @PatchMapping("/{productId}/remove")
    public ResponseEntity<Void> removeProduct(@PathVariable UUID productId, @RequestBody @Valid RemoveProductRequest remove) {
        productService.removeProduct(productId, remove);
        return ResponseEntity
            .noContent()
            .build();
    }

    @DeleteMapping("/{productId}")
    public ResponseEntity<Void> deleteProduct(@PathVariable UUID productId) {
        productService.deleteProduct(productId);
        return ResponseEntity
            .noContent()
            .build();
    }
}
