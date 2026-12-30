package com.example.JavaConnectDB.dtos;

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

public class OrderItemRequestDTO {
    
    private Long productId;
    private Integer quantity;

}
