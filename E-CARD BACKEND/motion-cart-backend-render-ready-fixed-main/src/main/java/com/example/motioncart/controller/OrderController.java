package com.example.motioncart.controller;

import com.example.motioncart.dto.OrderDTO;
import com.example.motioncart.entity.OrderEntity;
import com.example.motioncart.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderService service;
    public OrderController(OrderService service){ this.service = service; }

    @PostMapping
    public ResponseEntity<OrderEntity> create(@RequestBody OrderDTO dto){
        OrderEntity o = service.create(dto);
        return ResponseEntity.created(URI.create("/api/orders/"+o.getId())).body(o);
    }
}
