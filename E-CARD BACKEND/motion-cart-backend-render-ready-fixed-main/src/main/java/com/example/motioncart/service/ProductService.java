package com.example.motioncart.service;

import com.example.motioncart.dto.ProductDTO;
import com.example.motioncart.entity.Product;

import java.util.List;

public interface ProductService {
    Product create(ProductDTO dto);
    Product update(Long id, ProductDTO dto);
    void delete(Long id);
    Product getById(Long id);
    List<Product> listAll();
    List<Product> searchByName(String name);
}
