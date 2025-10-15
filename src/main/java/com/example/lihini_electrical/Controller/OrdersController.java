package com.example.lihini_electrical.Controller;

import com.example.lihini_electrical.DTO.*;
import com.example.lihini_electrical.DTO.TM.CartTM;
import com.example.lihini_electrical.Model.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;

import java.io.IOException;
import java.net.URL;
import java.sql.Date;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.ResourceBundle;

public class OrdersController implements Initializable {

    @FXML
    private Button AddToCartButton;

    @FXML
    private Label CustomerName;

    @FXML
    private Label CustomerNameLabel;

    @FXML
    private Label CustomeridLabel;

    @FXML
    private Label DateLabel;

    @FXML
    private DatePicker DateTextfield;

    @FXML
    private Button GoToDashboardButton;

    @FXML
    private AnchorPane MainAnchorpane;

    @FXML
    private ImageView MainImageview;

    @FXML
    private Label OrderidLabel;

    @FXML
    private Button PlaceOrderButton;

    @FXML
    private Label ProductIdLabel;

    @FXML
    private Label ProductName;

    @FXML
    private Label ProductNameLabel;

    @FXML
    private Label QTYLabel;

    @FXML
    private Label QTYOnHandLabel;

    @FXML
    private TextField QTYOnHandTextField;

    @FXML
    private TextField QTYTextfield;

    @FXML
    private Button ResetButton;

    @FXML
    private Label TiTleLabel;

    @FXML
    private Label UnitPrice;

    @FXML
    private Label UnitPriceLabel;

    @FXML
    private Label orderid;



    @FXML
    private ComboBox<String> ProductidCombobox;

    @FXML
    private ComboBox<String > CustomeridCombobox;

    @FXML
    private TableView<CartTM> OrdersTable;

    @FXML
    private TableColumn<CartTM, String> productidColumn;

    @FXML
    private TableColumn<CartTM, Integer> cartQtyColumn;

    @FXML
    private TableColumn<CartTM, String> nameColumn;

    @FXML
    private TableColumn<CartTM, Double> totalColumn;

    @FXML
    private TableColumn<CartTM, Double> unitPricecolumn;

    @FXML
    private TableColumn<?, ?> actionColumn;

    private final OrdersModel ordersModel = new OrdersModel();
    private final ProductModel productModel = new ProductModel();
    private final DeliveryModel deliveryModel = new DeliveryModel();
    private final CustomerModel customerModel = new CustomerModel();
    private final PaymentModel paymentModel = new PaymentModel();

    private final ObservableList<CartTM> cartTMS = FXCollections.observableArrayList();

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        setCellValues();

        try {
            refreshPage();
        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, "Fail to load data..!").show();
        }
    }

    private void setCellValues() {
        productidColumn.setCellValueFactory(new PropertyValueFactory<>("productId"));
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("productname"));
        cartQtyColumn.setCellValueFactory(new PropertyValueFactory<>("cartQuantity"));
        unitPricecolumn.setCellValueFactory(new PropertyValueFactory<>("unitPrice"));
        totalColumn.setCellValueFactory(new PropertyValueFactory<>("total"));
        actionColumn.setCellValueFactory(new PropertyValueFactory<>("removeBtn"));

        OrdersTable.setItems(cartTMS); // bind observable list
    }

    private void refreshPage() throws SQLException {
        orderid.setText(ordersModel.getNextOrderId());
        DateTextfield.setValue(LocalDate.parse(LocalDate.now().toString()));

        loadCustomerIds();
        loadProductId();

        CustomeridCombobox.getSelectionModel().clearSelection();
        ProductidCombobox.getSelectionModel().clearSelection();
        ProductName.setText("");
        QTYOnHandTextField.setText("");
        UnitPrice.setText("");
        QTYTextfield.setText("");
        CustomerName.setText("");

        // Clear the cart observable list
        cartTMS.clear();

        // Refresh the table to reflect changes
        OrdersTable.refresh();
    }

    private void loadProductId() throws SQLException {
        ArrayList<String> productIds = productModel.getAllProductIds();
        ObservableList<String> observableList = FXCollections.observableArrayList();
        observableList.addAll(productIds);
        ProductidCombobox.setItems(observableList);
    }

    private void loadCustomerIds() throws SQLException {
        ArrayList<String> customerIds = customerModel.getAllCustomerIds();
        ObservableList<String> observableList = FXCollections.observableArrayList();
        observableList.addAll(customerIds);
        CustomeridCombobox.setItems(observableList);
    }

    @FXML
    void CustomeridComboboxOnAction(ActionEvent event) throws SQLException {
        String selectedCustomerId = CustomeridCombobox.getSelectionModel().getSelectedItem();
        CustomerDTO customerDTO = customerModel.findById(selectedCustomerId);

        // If customer found (customerDTO not null)
        if (customerDTO != null) {

            // FIll customer related labels
            CustomerName.setText(customerDTO.getName());
        }
    }

    @FXML
    void GoToDashboardOnAction(ActionEvent event) throws IOException {
    AnchorPane load = FXMLLoader.load(getClass().getResource("/View/Dashboard.fxml"));
    MainAnchorpane.getChildren().clear();
    MainAnchorpane.getChildren().add(load);
    }

    @FXML
    void AddToCartOnAction(ActionEvent event) {
        String selectedProductId = ProductidCombobox.getValue();
        if (selectedProductId == null) {
            new Alert(Alert.AlertType.ERROR, "Please select product..!").show();
            return;
        }

        String cartQtyString = QTYTextfield.getText();
        if (!cartQtyString.matches("^[0-9]+$")) {
            new Alert(Alert.AlertType.ERROR, "Please enter valid quantity..!").show();
            return;
        }

        int cartQty = Integer.parseInt(cartQtyString);
        int qtyOnHand = Integer.parseInt(QTYOnHandTextField.getText());
        if (qtyOnHand < cartQty) {
            new Alert(Alert.AlertType.ERROR, "Not enough products..!").show();
            return;
        }

        String productName = ProductName.getText();
        double unitPrice = Double.parseDouble(UnitPrice.getText());
        double total = unitPrice * cartQty;
        String customerId = CustomeridCombobox.getValue();

        if (customerId == null) {
            new Alert(Alert.AlertType.ERROR, "Please select customer..!").show();
            return;
        }

        // Check if product already in cart
        for (CartTM cartTM : cartTMS) {
            if (cartTM.getProductId().equals(selectedProductId)) {
                double newQty = cartTM.getCartQuantity() + cartQty;
                cartTM.setCartQuantity(newQty);
                cartTM.setTotal(unitPrice * newQty);
                OrdersTable.refresh();
                return;
            }
        }

        // Create Remove button dynamically
        Button removeBtn = new Button("Remove");
        CartTM newCartTM = new CartTM(selectedProductId, productName, cartQty,
                unitPrice, total, customerId, removeBtn);

        removeBtn.setOnAction(e -> {
            cartTMS.remove(newCartTM);
            OrdersTable.refresh();
        });

        cartTMS.add(newCartTM);
        OrdersTable.setItems(cartTMS);

        // Clear input fields
        QTYTextfield.clear();
        ProductidCombobox.getSelectionModel().clearSelection();
    }

    @FXML
    void PlaceOrderOnAction(ActionEvent event) throws SQLException {
        if (OrdersTable.getItems().isEmpty()) {
            new Alert(Alert.AlertType.ERROR, "Please add products to cart..!").show();
            return;
        }
        if (CustomeridCombobox.getSelectionModel().isEmpty()) {
            new Alert(Alert.AlertType.ERROR, "Please select customer for place order..!").show();
            return;
        }

        String orderId = orderid.getText();
        Date dateOfOrder = Date.valueOf(DateTextfield.getValue());/*................*/
        String customerId = CustomeridCombobox.getValue();

        // List to hold order details
        ArrayList<OrdersAndProductDetailsDTO> ordersAndProductDetailsDTOS = new ArrayList<>();

        // Collect data for each item in the cart and add to order details array
        for (CartTM cartTM : cartTMS) {

            // Create order details for each cart item
            OrdersAndProductDetailsDTO orderDetailsDTO = new OrdersAndProductDetailsDTO(
                    orderId,                  // orderId from the order
                    cartTM.getProductId(),    // productId
                    cartTM.getCartQuantity(), // cartQuantity
                    cartTM.getUnitPrice()     // unitPrice
            );


            // Add to order details array
            ordersAndProductDetailsDTOS.add(orderDetailsDTO);
        }

        // Create an OrderDTO with relevant order data
        OrdersDTO orderDTO = new OrdersDTO(
                orderId,
                customerId,
                dateOfOrder,
                ordersAndProductDetailsDTOS
        );

        boolean isSaved = ordersModel.saveOrder(orderDTO);

        if (isSaved) {
            new Alert(Alert.AlertType.INFORMATION, "Order saved..!").show();

            // Reset the page after placing the order
            refreshPage();
        } else {
            new Alert(Alert.AlertType.ERROR, "Order fail..!").show();
        }
    }

    @FXML
    void ProductidComboboxOnAction(ActionEvent event) throws SQLException {
        String selectedProductId = ProductidCombobox.getSelectionModel().getSelectedItem();
        ProductDTO productDTO = productModel.findById(selectedProductId);

        // If customer found (customerDTO not null)
        if (productDTO != null) {
            ProductName.setText(productDTO.getName());
            QTYOnHandTextField.setText(productDTO.getQuantity().toString());
            UnitPrice.setText(String.valueOf(productDTO.getPrice()));
        }
    }

    @FXML
    void ResetOnAction(ActionEvent event) throws SQLException {
    refreshPage();
    }

}
