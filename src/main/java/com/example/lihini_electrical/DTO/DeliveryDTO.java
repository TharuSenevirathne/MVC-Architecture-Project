package com.example.lihini_electrical.DTO;

import lombok.*;

import java.sql.Date;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString

public class DeliveryDTO {
    private String deliveryId;
    private String address;
    private Date date;
    private String vehicleId;
}
