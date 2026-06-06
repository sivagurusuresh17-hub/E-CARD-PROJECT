package com.example.motioncart.service.impl;

import com.example.motioncart.dto.OrderDTO;
import com.example.motioncart.entity.OrderEntity;
import com.example.motioncart.entity.Product;
import com.example.motioncart.exception.ResourceNotFoundException;
import com.example.motioncart.repository.OrderRepository;
import com.example.motioncart.repository.ProductRepository;
import com.example.motioncart.service.OrderService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepo;
    private final ProductRepository productRepo;

    public OrderServiceImpl(OrderRepository orderRepo, ProductRepository productRepo){
        this.orderRepo = orderRepo; this.productRepo = productRepo;
    }

    @Override
    @Transactional
    public OrderEntity create(OrderDTO dto){
        Product p = productRepo.findById(dto.getProductId()).orElseThrow(() -> new ResourceNotFoundException("Product not found: "+dto.getProductId()));
        if(p.getStock() < dto.getQuantity()) throw new IllegalArgumentException("Insufficient stock");
        p.setStock(p.getStock() - dto.getQuantity());
        productRepo.save(p);
        OrderEntity o = OrderEntity.builder()
                .userId(dto.getUserId())
                .productId(dto.getProductId())
                .quantity(dto.getQuantity())
                .totalPrice(p.getPrice() * dto.getQuantity())
                .status("CREATED")
                .build();
        return orderRepo.save(o);
    }
}
