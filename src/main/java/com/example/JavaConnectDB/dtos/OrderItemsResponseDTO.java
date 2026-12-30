package com.example.JavaConnectDB.dtos;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class OrderItemsResponseDTO {
    private Long productId;
    private String productName;
    private String image;
    private BigDecimal price;
    private BigDecimal subtotal;
    private Integer quantity;
}
