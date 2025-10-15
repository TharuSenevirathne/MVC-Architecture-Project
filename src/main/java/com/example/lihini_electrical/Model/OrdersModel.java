package com.example.lihini_electrical.Model;

import com.example.lihini_electrical.DB.DBConnection;
import com.example.lihini_electrical.DTO.OrdersAndProductDetailsDTO;
import com.example.lihini_electrical.DTO.OrdersDTO;
import com.example.lihini_electrical.Util.CrudUtil;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class OrdersModel {

    private final OrdersAndProductDetailsModel ordersAndProductDetailsModel = new OrdersAndProductDetailsModel();

    // Get next Order ID
    public String getNextOrderId() throws SQLException {
        ResultSet rst = CrudUtil.execute("SELECT order_id FROM Orders ORDER BY order_id DESC LIMIT 1");
        if (rst.next()) {
            String lastId = rst.getString(1);
            int newId = Integer.parseInt(lastId.substring(1)) + 1;
            return String.format("O%03d", newId);
        }
        return "O001";
    }

    // Get all Order IDs
    public ArrayList<String> getAllOrderIds() throws SQLException {
        ResultSet rst = CrudUtil.execute("SELECT order_id FROM Orders");
        ArrayList<String> orderIds = new ArrayList<>();
        while (rst.next()) orderIds.add(rst.getString(1));
        return orderIds;
    }

    // Save an order with order details in a transaction
    public boolean saveOrder(OrdersDTO orderDTO) throws SQLException {
        Connection connection = DBConnection.getInstance().getConnection();
        try {
            connection.setAutoCommit(false);

            // 1️⃣ Save order
            boolean isOrderSaved = CrudUtil.execute(
                    "INSERT INTO Orders(order_id, customer_id, date) VALUES (?, ?, ?)",
                    orderDTO.getOrderId(),
                    orderDTO.getCustomerId(),
                    orderDTO.getDate()
            );

            // 2️⃣ Save order details
            boolean isOrderDetailsSaved = false;
            if (isOrderSaved) {
                isOrderDetailsSaved = ordersAndProductDetailsModel.saveOrderDetailsList(
                        orderDTO.getOrdersAndProductDetailsDTOS()
                );
            }

            // 3️⃣ Commit or rollback
            if (isOrderSaved && isOrderDetailsSaved) {
                connection.commit();
                return true;
            } else {
                connection.rollback();
                return false;
            }

        } catch (Exception e) {
            connection.rollback();
            e.printStackTrace();
            return false;
        } finally {
            connection.setAutoCommit(true);
        }
    }

    // Find an order by ID
    public OrdersDTO findById(String orderId) throws SQLException {
        ResultSet rst = CrudUtil.execute("SELECT * FROM Orders WHERE order_id=?", orderId);
        if (rst.next()) {
            return new OrdersDTO(
                    rst.getString("order_id"),
                    rst.getString("customer_id"),
                    rst.getDate("date"),
                    new ArrayList<>() // order details can be loaded separately
            );
        }
        return null;
    }
}
