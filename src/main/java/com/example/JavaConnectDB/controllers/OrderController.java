package com.example.JavaConnectDB.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.JavaConnectDB.dtos.CreateOrderRequestDTO;
import com.example.JavaConnectDB.dtos.GetOrderSummaryResponseDto;
import com.example.JavaConnectDB.dtos.OrderResponseDTO;
import com.example.JavaConnectDB.dtos.UpdateOrderRequestDTO;
import com.example.JavaConnectDB.service.OrderService;
import com.example.JavaConnectDB.utils.ApiResponse;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RestController

@RequestMapping("/api/v1/orders")
public class OrderController {
        
    private final OrderService orderService;


    @GetMapping
    public ResponseEntity<ApiResponse<List<OrderResponseDTO>>> getAllOrder(){
       
        return ResponseEntity.ok(ApiResponse.success(orderService.getAllOrder(), "Order fetched successfully!!"));
    }

    
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<OrderResponseDTO>> getOrderById(@PathVariable Long id){
        OrderResponseDTO order=orderService.getOrderById(id);
        return ResponseEntity.ok(ApiResponse.success(order, "Order fetched success"));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteById(@PathVariable Long id){
        orderService.DeleteById(id);
        return ResponseEntity.ok(ApiResponse.success(null, "Order deleted success"));
    }

 
    @PostMapping("/create")
    public ResponseEntity<ApiResponse<OrderResponseDTO>> createOrder(@RequestBody CreateOrderRequestDTO createorderReqDto){
        return ResponseEntity.status(HttpStatus.CREATED)
        .body(ApiResponse.success(orderService.CreateOrder(createorderReqDto),"order created successfully!!"));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<OrderResponseDTO>> updateOrderById(@PathVariable Long id,@RequestBody UpdateOrderRequestDTO updateorderReqDto){
          System.out.println("Controller DTO: " + updateorderReqDto);
        
        return ResponseEntity.ok(ApiResponse.success(orderService.updateOrder(id,updateorderReqDto), "Order updated successfully"));   
    }

    @GetMapping("/summary/{id}")
    public ResponseEntity<ApiResponse<GetOrderSummaryResponseDto>> getSummaryById(@PathVariable Long id){
        return ResponseEntity.ok(ApiResponse.success(orderService.getOrderSummary(id), "order summary fetch success"));


    }
  

    
}
