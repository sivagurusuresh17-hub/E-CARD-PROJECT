package com.example.motioncart.service.impl;

import com.example.motioncart.dto.ProductDTO;
import com.example.motioncart.entity.Product;
import com.example.motioncart.exception.ResourceNotFoundException;
import com.example.motioncart.repository.ProductRepository;
import com.example.motioncart.service.ProductService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository repo;

    public ProductServiceImpl(ProductRepository repo){ this.repo = repo; }

    @Override
    public Product create(ProductDTO dto){
        Product p = Product.builder()
                .name(dto.getName())
                .description(dto.getDescription())
                .price(dto.getPrice())
                .stock(dto.getStock())
                .build();
        return repo.save(p);
    }

    @Override
    public Product update(Long id, ProductDTO dto){
        Product p = repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Product not found: "+id));
        p.setName(dto.getName());
        p.setDescription(dto.getDescription());
        p.setPrice(dto.getPrice());
        p.setStock(dto.getStock());
        return repo.save(p);
    }

    @Override
    public void delete(Long id){
        Product p = repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Product not found: "+id));
        repo.delete(p);
    }

    @Override
    public Product getById(Long id){
        return repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Product not found: "+id));
    }

    @Override
    public List<Product> listAll(){ return repo.findAll(); }

    @Override
    public List<Product> searchByName(String name){ return repo.findByNameContainingIgnoreCase(name); }
}
