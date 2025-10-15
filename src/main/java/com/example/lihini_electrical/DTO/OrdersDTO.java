package com.example.lihini_electrical.DTO;

import lombok.*;

import java.sql.Date;
import java.util.ArrayList;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString

public class OrdersDTO {
    private String orderId;
    private String customerId;
    private Date date;

    private ArrayList<OrdersAndProductDetailsDTO> ordersAndProductDetailsDTOS;

}
