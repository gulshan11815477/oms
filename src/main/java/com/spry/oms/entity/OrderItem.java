package com.spry.oms.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "t_order_item", schema = "spry_oms")
@Data
public class OrderItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id", nullable = false)
    private Order order;

    private String productName;
    private double price;
    private int quantity;

}
