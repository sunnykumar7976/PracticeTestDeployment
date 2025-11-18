package io.pragra.practiceTest.controller;


import io.pragra.practiceTest.entity.ProductEntity;
import io.pragra.practiceTest.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductController {
    @Autowired
    ProductService productService;

    @PostMapping("/create")
    public ProductEntity create(@RequestBody ProductEntity p) {
        return productService.create(p);
    }

    @GetMapping("/getAll")
    public List<ProductEntity> getAllProducts() {
        return productService.list();
    }

    @GetMapping("/{id}")
    public ProductEntity get(@PathVariable Integer id) {
        return productService.getProductsById(id);
    }

    @PutMapping("/update/{id}")
    public ProductEntity update(@PathVariable Double price, @RequestBody ProductEntity p) {
        return productService.update(price, p);
    }


    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        productService.delete(id);
    }




}
