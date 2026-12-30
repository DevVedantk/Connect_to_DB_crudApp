package com.example.JavaConnectDB.adapters;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.example.JavaConnectDB.dtos.OrderItemsResponseDTO;
import com.example.JavaConnectDB.dtos.OrderResponseDTO;
import com.example.JavaConnectDB.repositories.OrderProductRepository;
import com.example.JavaConnectDB.schema.Order;
import com.example.JavaConnectDB.schema.OrderProducts;

import lombok.RequiredArgsConstructor;
@Component
@RequiredArgsConstructor
public class OrderAdapter { 

       private final OrderProductRepository orderproductsRepository;

    public List<OrderResponseDTO> mapToGetOrderResponseDtoList(List<Order> orders) {
        return orders.stream()
                .map(this::mapToGetOrderResponseDto)
                .collect(Collectors.toList());
    }

    public OrderResponseDTO mapToGetOrderResponseDto(Order order) {

        List<OrderProducts> orderProducts = orderproductsRepository.findByOrderId(order.getId());
        List<OrderItemsResponseDTO> items = mapToOrderItemResponseDto(orderProducts);
        
        return OrderResponseDTO.builder()
        .id(order.getId())
        .status(order.getStatus())
        .createdAt(order.getCreatedAt())
        .updatedAt(order.getUpdatedAt())
        .items(items).build();
   
    }

 public List<OrderItemsResponseDTO> mapToOrderItemResponseDto(
        List<OrderProducts> orderProducts) {

    return orderProducts.stream().map(op -> OrderItemsResponseDTO.builder()
            .productId(op.getProduct().getId())
            .productName(op.getProduct().getTitle())
            .image(op.getProduct().getImage())
            .price(op.getProduct().getPrice())
            .quantity(op.getQuantity())
            .subtotal(op.getProduct().getPrice().multiply(BigDecimal.valueOf(op.getQuantity())))
            .build())
            .collect(Collectors.toList());
}
}