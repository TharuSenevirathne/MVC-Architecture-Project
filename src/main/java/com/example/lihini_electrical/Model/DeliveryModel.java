package com.example.lihini_electrical.Model;

import com.example.lihini_electrical.DTO.DeliveryDTO;
import com.example.lihini_electrical.Util.CrudUtil;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class DeliveryModel {

    // Get All Deliveries
    public static ArrayList<DeliveryDTO> getAllDeliveries() throws SQLException {
        ResultSet rst = CrudUtil.execute("select * from Delivery");

        ArrayList<DeliveryDTO> deliveryDTOS = new ArrayList<>();

        while (rst.next()) {
            DeliveryDTO deliveryDTO = new DeliveryDTO(
                    rst.getString(1),
                    rst.getString(2),
                    rst.getDate(3),
                    rst.getString(4)
            );
            deliveryDTOS.add(deliveryDTO);
        }
        return deliveryDTOS;
    }

    // Get Next Delivery Id
    public String getNextDeliveryId() throws SQLException {
        ResultSet rst = CrudUtil.execute("select delivery_id   from Delivery order by delivery_id   desc limit 1");

        if (rst.next()) {
            String lastId = rst.getString(1);
            String subString = lastId.substring(1);
            int i = Integer.parseInt(subString);
            int newIdIndex = i + 1;
            return String.format("D%03d", newIdIndex);
        }
        return "D001";
    }

    public boolean saveDelivery(DeliveryDTO deliveryDTO) throws SQLException {
        return CrudUtil.execute("insert into Delivery values (?,?,?,?)",
                deliveryDTO.getDeliveryId(),
                deliveryDTO.getAddress(),
                deliveryDTO.getDate(),
                deliveryDTO.getVehicleId()
        );
    }

    public boolean updateDelivery(DeliveryDTO deliveryDTO) throws SQLException {
        return CrudUtil.execute("update Delivery set address =? ,delivery_date =?,vehicle_id =? where delivery_id  =?",
                deliveryDTO.getAddress(),
                deliveryDTO.getDate(),
                deliveryDTO.getVehicleId(),
                deliveryDTO.getDeliveryId()
        );
    }

    // delete delivery
    public boolean deleteDelivery(String deliveryId) throws SQLException {
        return CrudUtil.execute("delete from Delivery where delivery_id =?", deliveryId);
    }

    // get all delivery ids
    public ArrayList<String> getAllDeliveryIds() throws SQLException {
        ResultSet rst = CrudUtil.execute("select delivery_id  from Delivery");

        ArrayList<String> deliveryIds = new ArrayList<>();

        while (rst.next()) {
            deliveryIds.add(rst.getString(1));
        }
        return deliveryIds;
    }

    // find delivery by id
    public DeliveryDTO findById(String selectedDeliveryId) throws SQLException {
        ResultSet rst = CrudUtil.execute("select * from Delivery where delivery_id =?", selectedDeliveryId);

        if (rst.next()) {
            return new DeliveryDTO(
                    rst.getString(1),
                    rst.getString(2),
                    rst.getDate(3),
                    rst.getString(4)
            );
        }
        return null;
    }
}
