package com.example.JavaConnectDB.dtos;

import java.time.LocalDateTime;
import java.util.List;

import com.example.JavaConnectDB.schema.OrderStatus;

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
public class OrderResponseDTO {

    private Long id; 
    private OrderStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private List<OrderItemsResponseDTO> items; 
}
