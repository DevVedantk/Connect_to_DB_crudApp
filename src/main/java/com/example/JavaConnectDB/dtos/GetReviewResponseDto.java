package com.example.JavaConnectDB.dtos;


import java.math.BigDecimal;
import java.time.LocalDateTime;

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
public class GetReviewResponseDto {
    
    private Long id;
    private String comment;
    private Long productId;
    private Long orderId;
    private LocalDateTime createdAt;
    private BigDecimal rating;
}
