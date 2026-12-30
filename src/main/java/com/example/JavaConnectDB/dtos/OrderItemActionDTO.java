package com.example.JavaConnectDB.dtos;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data

public class OrderItemActionDTO {
    
    private Long productId;
    private Integer quantity;
    private OrderItemAction action;
}
