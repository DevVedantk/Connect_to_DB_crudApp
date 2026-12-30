package com.example.JavaConnectDB.schema;

import java.time.LocalDateTime;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import jakarta.persistence.Column;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@MappedSuperclass
// see category and product both need id as primary key so inspite of keep it in both file
// we create base class and it will act as parent class and other class will extend it 
// and in springboot if we want inheritance we need @MappedSuperclass annotation else it will not work
// and yes we don't want separate table for this base class.
@EntityListeners(AuditingEntityListener.class)
public class BaseEntity {
     
    @Column(nullable = false)
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    
    @CreatedDate
    @Column(name = "created_at",nullable = false,updatable = false)
    private LocalDateTime createdAt;


    @LastModifiedDate
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    
    @Column(name = "deleted_at")
    private LocalDateTime deletedAt;
}
