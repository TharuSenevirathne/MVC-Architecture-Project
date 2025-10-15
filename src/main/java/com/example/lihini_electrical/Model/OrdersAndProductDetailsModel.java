package com.example.lihini_electrical.Model;

import com.example.lihini_electrical.DTO.OrdersAndProductDetailsDTO;
import com.example.lihini_electrical.Util.CrudUtil;

import java.sql.SQLException;
import java.util.List;

public class OrdersAndProductDetailsModel {

    // Save all order details
    public boolean saveOrderDetailsList(List<OrdersAndProductDetailsDTO> orderDetailsList) throws SQLException {
        for (OrdersAndProductDetailsDTO detail : orderDetailsList) {
            boolean isSaved = CrudUtil.execute(
                    "INSERT INTO OrdersAndProductDetails(order_id, product_id, cart_quantity, unit_price) VALUES (?, ?, ?, ?)",
                    detail.getOrderId(),
                    detail.getProductId(),
                    detail.getCartQuantity(),
                    detail.getUnitprice()
            );
            if (!isSaved) return false; // if any insert fails, return false
        }
        return true;
    }
}
