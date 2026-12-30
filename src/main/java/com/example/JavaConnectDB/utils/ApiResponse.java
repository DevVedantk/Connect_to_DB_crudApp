package com.example.JavaConnectDB.utils;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class ApiResponse<T> {
    private String message;
    private boolean success;
    private String error;
    private T data;
    
    
    public static <T> ApiResponse<T> success(T data,String message){
        return ApiResponse.<T>builder().success(true)
        .message(message).data(data).build();
    }


    
    public static <T> ApiResponse<T> error(String error,String message){
        return ApiResponse.<T>builder().success(false)
        .message(message).error(error).build();
    }

}
