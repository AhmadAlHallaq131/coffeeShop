package com.mainprofile.coffeeshop.service;

import com.mainprofile.coffeeshop.model.Product;
import com.mainprofile.coffeeshop.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service

public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepository productRepository;
    @Override
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }
    @Override
    public void saveProduct(Product product) {
        this.productRepository.save(product);
    }

    @Override
    public Product getProductById(int id){
        Optional<Product> OP = productRepository.findById(id);
        Product P = null;
        if (OP.isPresent()){
            P = OP.get();
        }else{
            throw new RuntimeException("Product not found for id : " + id);
        }
        return P;
    }

    @Override
    public void deleteProductById(int id){
        productRepository.deleteById(id);
    }
}
