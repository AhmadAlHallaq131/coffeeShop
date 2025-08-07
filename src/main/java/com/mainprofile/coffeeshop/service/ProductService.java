package com.mainprofile.coffeeshop.service;

import  com.mainprofile.coffeeshop.model.Product;

import java.awt.color.ProfileDataException;
import java.util.List;

public interface ProductService {
    List<Product> getAllProducts();
    void saveProduct(Product product);
    Product getProductById(int id);
    void deleteProductById(int id);

}
