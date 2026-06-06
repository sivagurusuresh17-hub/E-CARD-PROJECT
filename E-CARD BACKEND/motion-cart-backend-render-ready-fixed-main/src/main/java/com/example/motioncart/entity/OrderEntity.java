package com.example.motioncart.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "orders_table")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class OrderEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long userId;
    private Long productId;
    private Integer quantity;
    private Double totalPrice;
    private String status; // CREATED, CANCELLED, COMPLETED
}
