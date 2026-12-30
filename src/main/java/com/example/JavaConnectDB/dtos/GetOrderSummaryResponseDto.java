package com.example.JavaConnectDB.dtos;
import java.time.LocalDateTime;
import java.util.List;
import java.math.BigDecimal;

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

public class GetOrderSummaryResponseDto {
     
    private Long id;
    private BigDecimal totalPrice;
    private Integer totalItem;
    private List<OrderItemsResponseDTO> orderItems;
    private OrderStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

}
