package com.example.motioncart.service;

import com.example.motioncart.dto.OrderDTO;
import com.example.motioncart.entity.OrderEntity;

public interface OrderService {
    OrderEntity create(OrderDTO dto);
}
