package com.example.notification_service.dto;

import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductEvent {
    private Long id;
    private String name;
    private BigDecimal price;
    private String type;
}