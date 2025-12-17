package com.ayshriv.MCP.Server.entity;

import jakarta.persistence.*;
import lombok.*;

@Data
@Entity
@Table(name="produts")
@AllArgsConstructor
@NoArgsConstructor
@RequiredArgsConstructor
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String category;
    private Double price;
    private Integer stock;

    public Product(String name, String category, double price, int stock) {
        this.name = name;
        this.category = category;
        this.price = price;
        this.stock = stock;
    }
}
