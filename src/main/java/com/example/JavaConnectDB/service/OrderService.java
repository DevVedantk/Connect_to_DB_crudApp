package com.example.JavaConnectDB.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.JavaConnectDB.adapters.OrderAdapter;
import com.example.JavaConnectDB.dtos.CreateOrderRequestDTO;
import com.example.JavaConnectDB.dtos.GetOrderSummaryResponseDto;
import com.example.JavaConnectDB.dtos.OrderItemActionDTO;
import com.example.JavaConnectDB.dtos.OrderItemsResponseDTO;
import com.example.JavaConnectDB.dtos.OrderResponseDTO;
import com.example.JavaConnectDB.dtos.UpdateOrderRequestDTO;
import com.example.JavaConnectDB.exceptions.ResourceNotFoundException;
import com.example.JavaConnectDB.repositories.OrderProductRepository;
import com.example.JavaConnectDB.repositories.OrderRepository;
import com.example.JavaConnectDB.repositories.ProductRepository;
import com.example.JavaConnectDB.schema.Order;
import com.example.JavaConnectDB.schema.OrderProducts;
import com.example.JavaConnectDB.schema.OrderStatus;
import com.example.JavaConnectDB.schema.Product;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OrderService {
   
    private final ProductRepository productRepo;
    private final OrderRepository orderRepo;
    private final OrderProductRepository orderProductRepo;
    private final OrderAdapter orderAdapter;


    public List<OrderResponseDTO> getAllOrder(){
        List<Order> orders=orderRepo.findAll();
          
      return orderAdapter.mapToGetOrderResponseDtoList(orders);
        // now we have to convert orders into orderResponseDTO type conversion we want
       // becuase we have fetch order but return type is orderResponseDTO     
    }

    public OrderResponseDTO getOrderById(Long id){
        Order order=orderRepo.findById(id)
         .orElseThrow(() -> new ResourceNotFoundException("order not found"));
        return orderAdapter.mapToGetOrderResponseDto(order);
    }

    public void DeleteById(Long id){
       Order order=orderRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Order not found!!"));
       orderRepo.delete(order);
    }



    // this is very bad approach this is creating N+1 query problem 
    // in loop every time we are doing db call


    // public void CreateOrder(CreateOrderRequestDTO createorderReqDTO){
    //       Order order=Order.builder().status(OrderStatus.PENDING).build();
          
    //       orderRepo.save(order);

    //       if(createorderReqDTO.getOrderItems()!=null){
    //         for(var itemDto:createorderReqDTO.getOrderItems()){
    //             Product product=productRepo.findById(itemDto.getProductId())
    //             .orElseThrow(()-> new ResourceNotFoundException("product not found"));

              
    //             OrderProducts orderProduct=OrderProducts.builder()
    //                             .order(order)
    //                             .product(product)
    //                             .quantity(itemDto.getQuantity()!=null ? itemDto.getQuantity() :1)
    //                             .build();
               
    //            orderProductRepo.save(orderProduct);                 
    //         }
    //       }

        

    // }



    // better approach
    @Transactional
    public OrderResponseDTO CreateOrder(CreateOrderRequestDTO createorderReqDTO){
            Order order=Order.builder().status(OrderStatus.PENDING).build();  
            
             orderRepo.save(order);

             if(createorderReqDTO.getOrderItems()!=null){
       List<Long>productIds=createorderReqDTO.getOrderItems().stream().map(item->
        item.getProductId()).collect(Collectors.toList());
        
        List<Product>products=productRepo.findAllById(productIds);

        // id, product
        Map<Long,Product>productMap=products.stream().collect(Collectors.toMap(Product::getId,Function.identity()));


        for(Long id:productIds){
            if(!productMap.containsKey(id)){
                throw new ResourceNotFoundException("product not found");
            }
        }


        List<OrderProducts>orderproducts=new ArrayList<>();

          for(var itemDto:createorderReqDTO.getOrderItems()){
               Product product=productMap.get(itemDto.getProductId());

               orderproducts.add(OrderProducts.builder()
            .order(order).product(product)
            .quantity(itemDto.getQuantity()!=null ? itemDto.getQuantity() :1)
            .build());
          }   
          orderProductRepo.saveAll(orderproducts);

             }

              return orderAdapter.mapToGetOrderResponseDto(order);



    }

    // for creating order
    // user -> add item to cart -> new order (PENDING STATE)
    // user add more item -> same order will get updated
    // during check out order will update to SUCCESS/FAILURE if payment fails









    @Transactional
    public OrderResponseDTO updateOrder(Long id, UpdateOrderRequestDTO updateOrderRequestDto) {
        Order order = orderRepo.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Order not found with id: " + id));

        
        if(updateOrderRequestDto.getStatus() != null) {
            order.setStatus(updateOrderRequestDto.getStatus());
            orderRepo.save(order);
        }

        if(updateOrderRequestDto.getOrderItems() != null) {
            List<Long> productIds = updateOrderRequestDto.getOrderItems().stream().map(item -> item.getProductId()).collect(Collectors.toList());

            List<Product> products = productRepo.findAllById(productIds);

            Map<Long, Product> productMap = products.stream().collect(Collectors.toMap(Product::getId, Function.identity()));
            
            for(var pid : productIds) {
                if(!productMap.containsKey(pid)) {
                    throw new ResourceNotFoundException("Product not found with id: " + pid);
                }
            }

            List<OrderProducts> toSave = new ArrayList<>();
            List<OrderProducts> toDelete = new ArrayList<>();

            Map<Long, OrderProducts> existingItems = orderProductRepo.findByOrderWithProduct(order)
                .stream().collect(Collectors.toMap(op -> op.getProduct().getId(), Function.identity()));

            for(OrderItemActionDTO itemAction : updateOrderRequestDto.getOrderItems()) {
                Product product = productMap.get(itemAction.getProductId());

                OrderProducts existing = existingItems.get(product.getId());

                switch(itemAction.getAction()) {
                    case ADD -> {
                        if(existing != null) {
                            int addQty = (itemAction.getQuantity() != null ? itemAction.getQuantity() : 1);
                            existing.setQuantity(existing.getQuantity() + addQty);
                            toSave.add(existing);
                        } else {
                            OrderProducts newItem = OrderProducts
                                                    .builder()
                                                    .order(order)
                                                    .product(product)
                                                    .quantity(itemAction.getQuantity() != null ? itemAction.getQuantity() : 1)
                                                    .build();
                            existingItems.put(product.getId(), newItem);
                            toSave.add(newItem);
                        }
                    }
                    case REMOVE -> {
                        if(existing == null) {
                            throw new ResourceNotFoundException("Product not found with id: " + product.getId());
                        }
                        toDelete.add(existing);
                        existingItems.remove(product.getId());
                    }
                    case INCREMENT -> {
                        if(existing == null) {
                            throw new ResourceNotFoundException("Product not found with id: " + product.getId());
                        }
                        existing.setQuantity(existing.getQuantity() + 1);
                        toSave.add(existing);

                    }
                    case DECREMENT -> {
                        if(existing == null) {
                            throw new ResourceNotFoundException("Product not found with id: " + product.getId());
                        }
                        if(existing.getQuantity() <= 1) {
                            toDelete.add(existing);
                            existingItems.remove(product.getId());
                        } else {
                            existing.setQuantity(existing.getQuantity() - 1);
                            toSave.add(existing);
                        }

                        
                    }
                }
                
            }

            if(!toSave.isEmpty()) {
                orderProductRepo.saveAll(toSave);
            }
            if(!toDelete.isEmpty()) {
                orderProductRepo.deleteAll(toDelete);
            }
            
        }

        return orderAdapter.mapToGetOrderResponseDto(order);

    }


    public GetOrderSummaryResponseDto getOrderSummary(Long id){
       Order order=orderRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Order not found"));


       List<OrderProducts> orderProducts=orderProductRepo.findByOrderWithProduct(order);
       List<OrderItemsResponseDTO> items=orderAdapter.mapToOrderItemResponseDto(orderProducts);

       int totalItems=orderProducts.stream().mapToInt(OrderProducts::getQuantity).sum();
       BigDecimal totalPrice=orderProducts.stream().map(op->op.getProduct().getPrice().multiply(BigDecimal.valueOf(op.getQuantity()))).
       reduce(BigDecimal.ZERO, BigDecimal::add);

       return GetOrderSummaryResponseDto.builder()
       .id(order.getId())
       .status(order.getStatus())
       .orderItems(items)
       .totalItem(totalItems)
       .totalPrice(totalPrice)
       .createdAt(order.getCreatedAt())
       .updatedAt(order.getUpdatedAt())
       .build();

     }

}
