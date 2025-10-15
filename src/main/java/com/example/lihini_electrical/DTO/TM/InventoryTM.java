package com.example.lihini_electrical.DTO.TM;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString

public class InventoryTM {
    private String inventoryId;
    private String type;
    private String stocklevel;
}
