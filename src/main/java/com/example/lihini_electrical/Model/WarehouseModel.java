package com.example.lihini_electrical.Model;

import com.example.lihini_electrical.DTO.WarehouseDTO;
import com.example.lihini_electrical.Util.CrudUtil;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class WarehouseModel {

    // Get All Warehouses
    public ArrayList<WarehouseDTO> getAllWarehouses() throws SQLException {
        ResultSet rst = CrudUtil.execute("select * from Warehouse");

        ArrayList<WarehouseDTO> warehouseDTOS = new ArrayList<>();

        while (rst.next()) {
            WarehouseDTO warehouseDTO = new WarehouseDTO(
                    rst.getString(1),
                    rst.getString(2),
                    rst.getString(3)
            );
            warehouseDTOS.add(warehouseDTO);
        }
        return warehouseDTOS;
    }

    // Get Next Warehouse Id
    public String getNextWarehouseId() throws SQLException {
        ResultSet rst = CrudUtil.execute("select warehouse_id  from Warehouse order by warehouse_id  desc limit 1");

        if (rst.next()) {
            String lastId = rst.getString(1);
            String subString = lastId.substring(1);
            int i = Integer.parseInt(subString);
            int newIdIndex = i + 1;
            return String.format("W%03d", newIdIndex);
        }
        return "W001";
    }

    // Save Warehouse
    public boolean saveWarehouse(WarehouseDTO warehouseDTO) throws SQLException {
        return CrudUtil.execute("insert into Warehouse values (?,?,?)",
                warehouseDTO.getWarehouseId(),
                warehouseDTO.getName(),
                warehouseDTO.getLocation()
        );
    }

    // Update Warehouse
    public boolean updateWarehouse(WarehouseDTO warehouseDTO) throws SQLException {
        return CrudUtil.execute(
                "UPDATE Warehouse SET name = ?, location = ? WHERE warehouse_id = ?",
                warehouseDTO.getName(),
                warehouseDTO.getLocation(),
                warehouseDTO.getWarehouseId()
        );
    }

    // Delete Warehouse
    public boolean deleteWarehouse(String warehouseId) throws SQLException {
        return CrudUtil.execute("delete from Warehouse where warehouse_id=?", warehouseId);
    }
}
