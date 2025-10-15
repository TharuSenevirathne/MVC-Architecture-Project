package com.example.lihini_electrical.Model;

import com.example.lihini_electrical.DTO.EmployeeDTO;
import com.example.lihini_electrical.Util.CrudUtil;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class EmployeeModel {

    // Get all employees
    public static ArrayList<EmployeeDTO> getAllEmployees() throws SQLException {
    ResultSet rst = CrudUtil.execute("select * from Employee");

    ArrayList<EmployeeDTO> employeeDTOS = new ArrayList<>();

    while (rst.next()){
        EmployeeDTO employeeDTO = new EmployeeDTO(
                rst.getString(1),
                rst.getString(2),
                rst.getString(3),
                rst.getString(4),
                rst.getString(5)
        );
        employeeDTOS.add(employeeDTO);
    }
    return employeeDTOS;
    }

    // Get next employee id
    public String getNextEmployeeId() throws SQLException {
        ResultSet rst = CrudUtil.execute("select employee_id  from Employee order by employee_id  desc limit 1");

        if (rst.next()) {
            String lastId = rst.getString(1);
            String subString = lastId.substring(1);
            int i = Integer.parseInt(subString);
            int newIdIndex = i + 1;
            return String.format("E%03d", newIdIndex);
        }
        return "E001";
    }

    // Delete employee
    public boolean deleteEmployee(String employeeId) throws SQLException {
        return CrudUtil.execute("delete from Employee where employee_id=?", employeeId);
    }

    // Save employee
    public boolean saveEmployee(EmployeeDTO employeeDTO) throws SQLException {
        return CrudUtil.execute("insert into Employee values (?,?,?,?,?)",
                employeeDTO.getEmployeeId(),
                employeeDTO.getName(),
                employeeDTO.getAddress(),
                employeeDTO.getPosition(),
                employeeDTO.getPhoneNumber()
        );
    }

    // Update employee
    public boolean updateEmployee(EmployeeDTO employeeDTO) throws SQLException {
        return CrudUtil.execute( "update Employee set name =? ,address=? ," +
                        "position=? ,phone_number =?  where employee_id=?",

                employeeDTO.getName(),
                employeeDTO.getAddress(),
                employeeDTO.getPosition(),
                employeeDTO.getPhoneNumber(),
                employeeDTO.getEmployeeId()
        );
    }

    // Get all employee ids
    public ArrayList<String> getAllEmployeeIds() throws SQLException {
        ResultSet rst = CrudUtil.execute("select employee_id from Employee");

        ArrayList<String> employeeIds = new ArrayList<>();

        while (rst.next()) {
            employeeIds.add(rst.getString(1));
        }
        return employeeIds;
    }

    // Find employee by id
    public EmployeeDTO findById(String selectedEmployeeId) throws SQLException {
        ResultSet rst = CrudUtil.execute("select * from Employee where employee_id=?", selectedEmployeeId);

        if (rst.next()) {
            return new EmployeeDTO(
                    rst.getString(1),
                    rst.getString(2),
                    rst.getString(3),
                    rst.getString(4),
                    rst.getString(5)
            );
        }
        return null;
    }
}
