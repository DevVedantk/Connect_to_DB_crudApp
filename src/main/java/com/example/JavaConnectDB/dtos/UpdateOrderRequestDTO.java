package com.example.JavaConnectDB.dtos;


import java.util.List;

import com.example.JavaConnectDB.schema.OrderStatus;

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
public class UpdateOrderRequestDTO {
       
    private OrderStatus status;
    private List<OrderItemActionDTO> orderItems;
    
}
