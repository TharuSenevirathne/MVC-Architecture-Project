package com.example.lihini_electrical.Model;

import com.example.lihini_electrical.DTO.VehicleDTO;
import com.example.lihini_electrical.Util.CrudUtil;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class VehicleModel {

    // Get All Vehicles
    public static ArrayList<VehicleDTO> getAllVehicles() throws SQLException {
        ResultSet rst = CrudUtil.execute("select * from Vehicle");

        ArrayList<VehicleDTO> vehicleDTOS = new ArrayList<>();

        while (rst.next()) {
            VehicleDTO vehicleDTO = new VehicleDTO(
                    rst.getString(1),
                    rst.getString(2)
            );
            vehicleDTOS.add(vehicleDTO);
        }
        return vehicleDTOS;
    }

    // Get Next Vehicle Id
    public String getNextVehicleId() throws SQLException {
        ResultSet rst = CrudUtil.execute("select vehicle_id from Vehicle order by vehicle_id desc limit 1");

        if (rst.next()) {
            String lastId = rst.getString(1);
            String subString = lastId.substring(1);
            int i = Integer.parseInt(subString);
            int newIdIndex = i + 1;
            return String.format("V%03d", newIdIndex);
        }
        return "V001";
    }

    // Save Vehicle
    public boolean saveVehicle(VehicleDTO vehicleDTO) throws SQLException {
        return CrudUtil.execute("insert into Vehicle values (?,?)",
                vehicleDTO.getVehicleId(),
                vehicleDTO.getType()
        );
    }

    // Delete Vehicle
    public boolean deleteVehicle(String vehicleId) throws SQLException {
        return CrudUtil.execute("delete from Vehicle where vehicle_id =?", vehicleId);
    }

    // Update Vehicle
    public boolean updateVehicle(VehicleDTO vehicleDTO) throws SQLException {
        return CrudUtil.execute( "update Vehicle set type  =? where vehicle_id =?",
                vehicleDTO.getType(),
                vehicleDTO.getVehicleId()
        );
    }

    // Get All Vehicle Ids
    public ArrayList<String> getAllVehicleIds() throws SQLException {
        ResultSet rst = CrudUtil.execute("select vehicle_id from Vehicle");

        ArrayList<String> vehicleIds = new ArrayList<>();

        while (rst.next()) {
            vehicleIds.add(rst.getString(1));
        }
        return vehicleIds;
    }

    // Find Vehicle By Id
    public VehicleDTO findById(String selectedVehicleId) throws SQLException {
        ResultSet rst = CrudUtil.execute("select * from Vehicle where vehicle_id=?", selectedVehicleId);

        if (rst.next()) {
            return new VehicleDTO(
                    rst.getString(1),
                    rst.getString(2)
            );
        }
        return null;
    }
}
