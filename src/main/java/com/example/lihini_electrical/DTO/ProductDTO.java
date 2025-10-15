package com.example.lihini_electrical.DTO;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString

public class ProductDTO {
    private String productId;
    private String name;
    private double price;
    private String quantity;
    private String inventoryId;
}
