package com.example.zairyoumager.entity;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class OrderEntity implements java.io.Serializable{

    private Integer orderId;
    private Integer orderNo;
    private LocalDate orderDate;  
    private LocalDate dueDate;     
    private String customerName;
    private String goodsName;
    private Integer pce;
    private String materialName;
    private double weight;
    private String memo;
   
}
