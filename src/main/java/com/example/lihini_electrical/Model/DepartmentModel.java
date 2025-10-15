package com.example.lihini_electrical.Model;

import com.example.lihini_electrical.DTO.DepartmentDTO;
import com.example.lihini_electrical.Util.CrudUtil;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class DepartmentModel {

    // Get all departments
    public ArrayList<DepartmentDTO> getAllDepartments() throws SQLException {
        ResultSet rst = CrudUtil.execute("select * from Department");

        ArrayList<DepartmentDTO> departmentDTOS = new ArrayList<>();

        while (rst.next()) {
            DepartmentDTO departmentDTO = new DepartmentDTO(
                    rst.getString(1),
                    rst.getString(2),
                    rst.getString(3)
            );
            departmentDTOS.add(departmentDTO);
        }
        return departmentDTOS;
    }

    // Get next department id
    public String getNextDepartmentId() throws SQLException {
        ResultSet rst = CrudUtil.execute("select department_id from Department order by department_id  desc limit 1");

        if (rst.next()) {
            String lastId = rst.getString(1);
            String subString = lastId.substring(1);
            int i = Integer.parseInt(subString);
            int newIdIndex = i + 1;
            return String.format("D%03d", newIdIndex);
        }
        return "D001";
    }

    // Save department
    public boolean saveDepartment(DepartmentDTO departmentDTO) throws SQLException {
        return CrudUtil.execute("insert into Department values (?,?,?)",
                departmentDTO.getDepartmentid(),
                departmentDTO.getName(),
                departmentDTO.getEmployeeid()
        );
    }

    // Update department
    public boolean updateDepartment(DepartmentDTO departmentDTO) throws SQLException {
        return CrudUtil.execute( "update Department set name =?, employee_id=? where department_id=?",
                departmentDTO.getName(),
                departmentDTO.getEmployeeid(),
                departmentDTO.getDepartmentid()
        );
    }

    // Delete department
    public boolean deleteDepartment(String departmentId) throws SQLException {
        return CrudUtil.execute("delete from Department where department_id=?", departmentId);
    }
}
