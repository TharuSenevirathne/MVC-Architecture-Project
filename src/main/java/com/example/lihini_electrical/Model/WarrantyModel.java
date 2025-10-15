package com.example.lihini_electrical.Model;

import com.example.lihini_electrical.DTO.WarrantyDTO;
import com.example.lihini_electrical.Util.CrudUtil;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class WarrantyModel {

    // Get All Warranties
    public ArrayList<WarrantyDTO> getAllWarranties() throws SQLException {
        ResultSet rst = CrudUtil.execute("select * from Warranty");

        ArrayList<WarrantyDTO> warrantyDTOS = new ArrayList<>();

        while (rst.next()) {
            WarrantyDTO warrantyDTO = new WarrantyDTO(
                    rst.getString(1),
                    rst.getString(2),
                    rst.getString(3),
                    rst.getDate(4)
            );
            warrantyDTOS.add(warrantyDTO);
        }
        return warrantyDTOS;
    }

    // Get Next Warranty Id
    public String getNextWarrantyId() throws SQLException {
        ResultSet rst = CrudUtil.execute("select warranty_id  from Warranty order by warranty_id  desc limit 1");

        if (rst.next()) {
            String lastId = rst.getString(1);
            String subString = lastId.substring(1);
            int i = Integer.parseInt(subString);
            int newIdIndex = i + 1;
            return String.format("W%03d", newIdIndex);
        }
        return "W001";
    }

    // Save Warranty
    public boolean saveWarranty(WarrantyDTO warrantyDTO) throws SQLException {
        return CrudUtil.execute("insert into Warranty values (?,?,?,?)",
                warrantyDTO.getWarrantyId(),
                warrantyDTO.getProductName(),
                warrantyDTO.getWarrantyPeriodTime(),
                warrantyDTO.getWarrantyStartDate()
        );
    }

    // Update Warranty
    public boolean updateWarranty(WarrantyDTO warrantyDTO) throws SQLException {
        return CrudUtil.execute( "update Warranty set product_name =? ,warranty_period_time =? ," +
                        "warranty_start_date =? where warranty_id =?",
                warrantyDTO.getProductName(),
                warrantyDTO.getWarrantyPeriodTime(),
                warrantyDTO.getWarrantyStartDate(),
                warrantyDTO.getWarrantyId()
        );
    }

    // Delete Warranty
    public boolean deleteWarranty(String warrantyId) throws SQLException {
        return CrudUtil.execute("delete from Warranty where warranty_id=?", warrantyId);
    }
}
