package com.example.lihini_electrical.Model;

import com.example.lihini_electrical.DTO.OrdersAndProductDetailsDTO;
import com.example.lihini_electrical.DTO.ProductDTO;
import com.example.lihini_electrical.Util.CrudUtil;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ProductModel {

    // Get All Products
    public ArrayList<ProductDTO> getAllProducts() throws SQLException {
        ResultSet rst = CrudUtil.execute("select * from Product");

        ArrayList<ProductDTO> productDTOS = new ArrayList<>();

        while (rst.next()) {
            ProductDTO productDTO = new ProductDTO(
                    rst.getString(1),
                    rst.getString(2),
                    rst.getDouble(3),
                    rst.getString(4),
                    rst.getString(5)
            );
            productDTOS.add(productDTO);
        }
        return productDTOS;

    }

    // Get the next product ID
    public String getNextProductId() throws SQLException {
        ResultSet rst = CrudUtil.execute("select product_id  from Product order by product_id  desc limit 1");

        if (rst.next()) {
            String lastId = rst.getString(1);
            String subString = lastId.substring(1);
            int i = Integer.parseInt(subString);
            int newIdIndex = i + 1;
            return String.format("P%03d", newIdIndex);
        }
        return "P001";
    }

    // Save a new product
    public boolean saveProduct(ProductDTO productDTO) throws SQLException {
        return CrudUtil.execute("insert into Product values (?,?,?,?,?)",
                productDTO.getProductId(),
                productDTO.getName(),
                productDTO.getPrice(),
                productDTO.getQuantity(),
                productDTO.getInventoryId()
        );
    }

    // Update a product
    public boolean updateProduct(ProductDTO productDTO) throws SQLException {
        return CrudUtil.execute(
                "UPDATE Product SET name = ?, price = ?, quantity = ?, inventory_id = ? WHERE product_id = ?",
                productDTO.getName(),
                productDTO.getPrice(),
                productDTO.getQuantity(),
                productDTO.getInventoryId(),
                productDTO.getProductId()
        );
    }



    // Delete a product by ID
    public boolean deleteProduct(String productId) throws SQLException {
        return CrudUtil.execute("delete from Product where product_id =?", productId);
    }

    // Get all product IDs
    public ArrayList<String> getAllProductIds() throws SQLException {
        // Execute SQL query to get all item IDs
        ResultSet rst = CrudUtil.execute("select product_id from Product");

        // Create an ArrayList to store the item IDs
        ArrayList<String> productIds = new ArrayList<>();

        // Iterate through the result set and add each item ID to the list
        while (rst.next()) {
            productIds.add(rst.getString(1));
        }

        // Return the list of item IDs
        return productIds;
    }

    // Find a product by ID
    public ProductDTO findById(String selectedProductId) throws SQLException {
        ResultSet rst = CrudUtil.execute("select * from Product where product_id=?", selectedProductId);

        if (rst.next()) {
            return new ProductDTO(
                    rst.getString(1),
                    rst.getString(2),
                    rst.getDouble(3),
                    rst.getString(4),
                    rst.getString(5)
            );
        }
        return null;
    }

    // Reduce quantity of a product when an order is placed
    public boolean reduceQty(OrdersAndProductDetailsDTO ordersAndProductDetailsDTO) throws SQLException {
        // Execute SQL query to update the product quantity in the database
        return CrudUtil.execute(
                "update Product set quantity = quantity - ? where product_id = ?",
                ordersAndProductDetailsDTO.getCartQuantity(),
                ordersAndProductDetailsDTO.getProductId()
        );
    }
}