package com.example.lihini_electrical.Model;

import com.example.lihini_electrical.DTO.SupplierDTO;
import com.example.lihini_electrical.Util.CrudUtil;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class SupplierModel {

    // Get all suppliers
    public ArrayList<SupplierDTO> getAllSuppliers() throws SQLException {
        ResultSet rst = CrudUtil.execute("select * from Supplier");

        ArrayList<SupplierDTO> supplierDTOS = new ArrayList<>();

        while (rst.next()) {
            SupplierDTO supplierDTO = new SupplierDTO(
                    rst.getString(1),
                    rst.getString(2),
                    rst.getString(3),
                    rst.getString(4)
            );
            supplierDTOS.add(supplierDTO);
        }
        return supplierDTOS;
    }

    // Get next supplier id
    public String getNextSupplierId() throws SQLException {
        ResultSet rst = CrudUtil.execute("select  supplier_id  from Supplier order by  supplier_id  desc limit 1");

        if (rst.next()) {
            String lastId = rst.getString(1);
            String subString = lastId.substring(1);
            int i = Integer.parseInt(subString);
            int newIdIndex = i + 1;
            return String.format("S%03d", newIdIndex);
        }
        return "S001";
    }

    // Save supplier
    public boolean saveSupplier(SupplierDTO supplierDTO) throws SQLException {
        return CrudUtil.execute("insert into Supplier values (?,?,?,?)",
                supplierDTO.getSupplierId(),
                supplierDTO.getName(),
                supplierDTO.getBrand(),
                supplierDTO.getPhoneNo()
        );
    }

    // Update supplier
    public boolean updateSupplier(SupplierDTO supplierDTO) throws SQLException {
        return CrudUtil.execute( "update Supplier set name =? ,brand=? ,phone_no =? where  supplier_id=?",
                supplierDTO.getName(),
                supplierDTO.getBrand(),
                supplierDTO.getPhoneNo(),
                supplierDTO.getSupplierId()
        );
    }

    // Delete supplier
    public boolean deleteSupplier(String supplierId) throws SQLException {
        return CrudUtil.execute("delete from Supplier where  supplier_id=?", supplierId);

    }
}
