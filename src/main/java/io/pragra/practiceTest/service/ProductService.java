package io.pragra.practiceTest.service;


import io.pragra.practiceTest.entity.ProductEntity;
import io.pragra.practiceTest.repo.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    @Autowired
    ProductRepo productRepo;

    public ProductEntity getProductsById(Integer id){
        return productRepo.findById(id).orElseThrow(() -> new RuntimeException("Product not found"));
    }

    public List<ProductEntity> list() {
        return productRepo.findAll();
    }

    public ProductEntity create(ProductEntity p) {
        return productRepo.save(p);
    }
    public ProductEntity update(Double id, ProductEntity p) {
        p.setPrice(id);
        return productRepo.save(p);
    }

    public void delete(Integer id) {
        productRepo.deleteById(id);
    }
}
