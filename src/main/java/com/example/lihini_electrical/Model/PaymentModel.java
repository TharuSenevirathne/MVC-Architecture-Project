package com.example.lihini_electrical.Model;

import com.example.lihini_electrical.DTO.PaymentDTO;
import com.example.lihini_electrical.Util.CrudUtil;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class PaymentModel {

    //get all payments
    public static ArrayList<PaymentDTO> getAllPayments() throws SQLException {
        ResultSet rst = CrudUtil.execute("select * from Payment");

        ArrayList<PaymentDTO> paymentDTOS = new ArrayList<>();

        while (rst.next()) {
            PaymentDTO paymentDTO = new PaymentDTO(
                    rst.getString(1),
                    rst.getDouble(2),
                    rst.getString(3),
                    rst.getDate(4)
            );
            paymentDTOS.add(paymentDTO);
        }
        return paymentDTOS;
    }

    //get next payment id
    public String getNextPaymentId() throws SQLException {
        ResultSet rst = CrudUtil.execute("select paymentID  from Payment order by paymentID  desc limit 1");

        if (rst.next()) {
            String lastId = rst.getString(1);
            String subString = lastId.substring(1);
            int i = Integer.parseInt(subString);
            int newIdIndex = i + 1;
            return String.format("P%03d", newIdIndex);
        }
        return "P001";
    }

    //save payment
    public boolean savePayment(PaymentDTO paymentDTO) throws SQLException {
        return CrudUtil.execute("insert into Payment values (?,?,?,?)",
                paymentDTO.getPaymentID(),
                paymentDTO.getAmount(),
                paymentDTO.getOrderItemName(),
                paymentDTO.getDate()
        );
    }

    //update payment
    public boolean updatePayment(PaymentDTO paymentDTO) throws SQLException {
        return CrudUtil.execute( "update Payment set amount =? ,orderItemName =? ,date =? where paymentID =?",
                paymentDTO.getAmount(),
                paymentDTO.getOrderItemName(),
                paymentDTO.getDate(),
                paymentDTO.getPaymentID()
        );
    }

    //delete payment
    public boolean deletePayment(String paymentId) throws SQLException {
        return CrudUtil.execute("delete from Payment where paymentID =?", paymentId);

    }

    //get all payment ids
    public ArrayList<String> getAllPaymentIds() throws SQLException {
        ResultSet rst = CrudUtil.execute("select paymentID from Payment");

        ArrayList<String> paymentIds = new ArrayList<>();

        while (rst.next()) {
            paymentIds.add(rst.getString(1));
        }
        return paymentIds;
    }

    //find by id
    public PaymentDTO findById(String selectedPaymentId) throws SQLException {
        ResultSet rst = CrudUtil.execute("select * from Payment where paymentID=?", selectedPaymentId);

        if (rst.next()) {
            return new PaymentDTO(
                    rst.getString(1),
                    rst.getDouble(2),
                    rst.getString(3),
                    rst.getDate(4)
            );
        }
        return null;
    }
}
