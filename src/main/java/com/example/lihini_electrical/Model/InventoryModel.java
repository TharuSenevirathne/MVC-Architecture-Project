package com.example.lihini_electrical.Model;

import com.example.lihini_electrical.DTO.InventoryDTO;
import com.example.lihini_electrical.Util.CrudUtil;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class InventoryModel {

    // Get all inventories
    public ArrayList<InventoryDTO> getAllInventories() throws SQLException {
        ResultSet rst = CrudUtil.execute("select * from Inventory");

        ArrayList<InventoryDTO> inventoryDTOS = new ArrayList<>();

        while (rst.next()) {
            InventoryDTO inventoryDTO = new InventoryDTO(
                    rst.getString(1),
                    rst.getString(2),
                    rst.getString(3)
            );
            inventoryDTOS.add(inventoryDTO);
        }
        return inventoryDTOS;
    }

    // Get next inventory id
    public String getNextInventoryId() throws SQLException {
        ResultSet rst = CrudUtil.execute("select inventory_id   from Inventory order by inventory_id   desc limit 1");

        if (rst.next()) {
            String lastId = rst.getString(1);
            String subString = lastId.substring(1);
            int i = Integer.parseInt(subString);
            int newIdIndex = i + 1;
            return String.format("I%03d", newIdIndex);
        }
        return "I001";
    }

    // Save inventory
    public boolean saveInventory(InventoryDTO inventoryDTO) throws SQLException {
        return CrudUtil.execute("insert into Inventory values (?,?,?)",
                inventoryDTO.getInventoryId(),
                inventoryDTO.getType(),
                inventoryDTO.getStocklevel()
        );
    }

    // Update inventory
    public boolean updateInventory(InventoryDTO inventoryDTO) throws SQLException {
        return CrudUtil.execute(
                "update Inventory set type =? ,stock_level =? where inventory_id =?",
                inventoryDTO.getType(),
                inventoryDTO.getStocklevel(),
                inventoryDTO.getInventoryId()
        );
    }


    // Delete inventory
    public boolean deleteInventory(String inventoryId) throws SQLException {
        return CrudUtil.execute("delete from Inventory where inventory_id  =?", inventoryId);
    }

    // Get all inventory ids
    public ArrayList<String> getAllInventoryIds() throws SQLException {
        ResultSet rst = CrudUtil.execute("select inventory_id  from Inventory");

        ArrayList<String> inventoryIds = new ArrayList<>();

        while (rst.next()) {
            inventoryIds.add(rst.getString(1));
        }
        return inventoryIds;
    }

    public InventoryDTO findById(String selectedInventoryId) throws SQLException {
        ResultSet rst = CrudUtil.execute("select * from Inventory where inventory_id =?", selectedInventoryId);

        if (rst.next()) {
            return new InventoryDTO(
                    rst.getString(1),
                    rst.getString(2),
                    rst.getString(3)
            );
        }
        return null;
    }
}
