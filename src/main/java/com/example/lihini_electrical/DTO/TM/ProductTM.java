package com.example.lihini_electrical.DTO.TM;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString


public class ProductTM {
    private String productId;
    private String name;
    private double price;
    private String quantity;
    private String inventoryId;
}
