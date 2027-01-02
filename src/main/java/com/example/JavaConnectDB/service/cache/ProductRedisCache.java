package com.example.JavaConnectDB.service.cache;

import java.time.Duration;
import java.util.Optional;


import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import com.example.JavaConnectDB.dtos.ProductResponseDTO;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import tools.jackson.databind.ObjectMapper;
@Service
@RequiredArgsConstructor
@Slf4j
public class ProductRedisCache {

    private static final String KEY_PRODUCT="Product:summary:";
    private static final Duration CACHE_TTL=Duration.ofMinutes(1);
    
    private final StringRedisTemplate stringRedisTemp;
    private final ObjectMapper objectmapper;

    public Optional<ProductResponseDTO> getProduct(Long id){
      String responseJSON=stringRedisTemp.opsForValue().get(KEY_PRODUCT+id);

      if(responseJSON==null) {
        log.info("cache miss occur for id "+id);
        return Optional.empty();}
      try {
        log.info("cache hit occur for id "+id);
        ProductResponseDTO response=objectmapper.readValue(responseJSON,ProductResponseDTO.class);
        return Optional.of(response); 
        
      } catch (Exception e) {
        
        // if we are getting exception then 
        // means our datais corrupted because it should be in 
        // form of String of JSON
        log.info("exception occur for id "+id);

        System.out.println(e.getMessage());
        stringRedisTemp.delete(KEY_PRODUCT+id);
        return Optional.empty();
      }
    }

    public void putProduct(Long id,ProductResponseDTO response){
        try{
            stringRedisTemp.opsForValue().set(KEY_PRODUCT+id,
                objectmapper.writeValueAsString(response)
            ,CACHE_TTL);
        } catch(Exception e){
           throw new RuntimeException("serialization error to string");
        }
    }







}
