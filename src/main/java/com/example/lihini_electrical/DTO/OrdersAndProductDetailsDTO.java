package com.example.lihini_electrical.DTO;

import lombok.*;

import java.sql.Date;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString

public class OrdersAndProductDetailsDTO {
    private String orderId;
    private String productId;
    private double cartQuantity;
    private double unitprice;
}