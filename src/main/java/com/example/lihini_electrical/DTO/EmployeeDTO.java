package com.example.lihini_electrical.DTO;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString

public class EmployeeDTO {
    private String employeeId;
    private String name;
    private String address;
    private String position;
    private String phoneNumber;
}
