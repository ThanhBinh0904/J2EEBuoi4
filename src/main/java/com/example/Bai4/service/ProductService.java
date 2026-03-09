package com.example.Bai4.service;

import com.example.Bai4.model.Product;
import com.example.Bai4.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    public List<Product> getAllProducts(){
        return productRepository.findAll();
    }

    public void saveProduct(Product product){
        productRepository.save(product);
    }

    public Product getProductById(Integer id){
        return productRepository.findById(id).orElse(null);
    }

    public void deleteProduct(Integer id){
        productRepository.deleteById(id);
    }
}