package com.example.motioncart.controller;

import com.example.motioncart.dto.ProductDTO;
import com.example.motioncart.entity.Product;
import com.example.motioncart.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    private final ProductService service;

    public ProductController(ProductService service){ this.service = service; }

    @PostMapping
    public ResponseEntity<Product> create(@RequestBody ProductDTO dto){
        Product p = service.create(dto);
        return ResponseEntity.created(URI.create("/api/products/"+p.getId())).body(p);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> get(@PathVariable Long id){ return ResponseEntity.ok(service.getById(id)); }

    @GetMapping
    public ResponseEntity<List<Product>> list(){ return ResponseEntity.ok(service.listAll()); }

    @PutMapping("/{id}")
    public ResponseEntity<Product> update(@PathVariable Long id, @RequestBody ProductDTO dto){
        return ResponseEntity.ok(service.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id){
        service.delete(id); return ResponseEntity.noContent().build();
    }

    @GetMapping("/search")
    public ResponseEntity<List<Product>> search(@RequestParam String q){ return ResponseEntity.ok(service.searchByName(q)); }
}
