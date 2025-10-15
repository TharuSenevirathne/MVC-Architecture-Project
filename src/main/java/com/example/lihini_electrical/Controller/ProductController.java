package com.example.lihini_electrical.Controller;

import com.example.lihini_electrical.DTO.ProductDTO;
import com.example.lihini_electrical.DTO.TM.ProductTM;
import com.example.lihini_electrical.Model.InventoryModel;
import com.example.lihini_electrical.Model.ProductModel;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;

import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Optional;
import java.util.ResourceBundle;

public class ProductController implements Initializable {
    @FXML
    private AnchorPane MainAnchorpane;

    @FXML
    private ImageView MainImageview;

    @FXML
    private ImageView LogoImageview;

    @FXML
    private Label InventoryidLabel;

    @FXML
    private Label TitleLabel;

    @FXML
    private Label proid;

    @FXML
    private Label NameLabel;

    @FXML
    private Label ProductidLabel;

    @FXML
    private Label PriceLabel;

    @FXML
    private TextField NameTextfield;

    @FXML
    private TextField PriceTextfield;

    @FXML
    private Button ResetButton;

    @FXML
    private Label QtyLabel;

    @FXML
    private TextField QtyTextfield;

    @FXML
    private Button SaveButton;

    @FXML
    private Button UpdateButton;

    @FXML
    private Button DeleteButton;

    @FXML
    private Button GoToDashBoardButton;

    @FXML
    private ComboBox<String> InventoryidCombobox;

    @FXML
    private TableView<ProductTM> ProductTable;

    @FXML
    private TableColumn<ProductTM, String> InventoryidColumn;

    @FXML
    private TableColumn<ProductTM, String> nameColumn;

    @FXML
    private TableColumn<ProductTM, Double > priceColumn;

    @FXML
    private TableColumn<ProductTM, String > productidColumn;

    @FXML
    private TableColumn<ProductTM, String> qtyColumn;

    // Product Model
    private final ProductModel productModel = new ProductModel();
    private final InventoryModel inventoryModel = new InventoryModel();

    // Initialize
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        productidColumn.setCellValueFactory(new PropertyValueFactory<>("productId"));
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        priceColumn.setCellValueFactory(new PropertyValueFactory<>("price"));
        qtyColumn.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        InventoryidColumn.setCellValueFactory(new PropertyValueFactory<>("inventoryId"));

        try {
            refreshPage();
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Failed to load Product id.").show();
        }
    }

    // Refresh Page
    private void refreshPage() throws SQLException {
        loadNextProductId();
        loadTableData();
        loadInventoryIds();

        SaveButton.setDisable(false);
        UpdateButton.setDisable(true);
        DeleteButton.setDisable(true);

        NameTextfield.setText(" ");
        PriceTextfield.setText(" ");
        QtyTextfield.setText(" ");
        InventoryidCombobox.getSelectionModel().clearSelection();
    }

    // Load Inventory Ids
    private void loadInventoryIds() throws SQLException {
        ArrayList<String> inventoryIds = inventoryModel.getAllInventoryIds();
        ObservableList<String> observableList = FXCollections.observableArrayList(inventoryIds);
        InventoryidCombobox.setItems(observableList);
    }

    // Load Table Data
    private void loadTableData() throws SQLException {
        ArrayList<ProductDTO> productDTOS = productModel.getAllProducts();

        ObservableList<ProductTM> productTMS = FXCollections.observableArrayList();

        for (ProductDTO productDTO : productDTOS) {
            ProductTM productTM = new ProductTM(
                    productDTO.getProductId(),
                    productDTO.getName(),
                    productDTO.getPrice(),
                    productDTO.getQuantity(),
                    productDTO.getInventoryId()
            );
            productTMS.add(productTM);
        }
        ProductTable.setItems(productTMS);
    }

    // Load Next Product Id
    private void loadNextProductId() throws SQLException {
        String nextProductId = productModel.getNextProductId();
        proid.setText(nextProductId);
    }

    // Delete Product
    @FXML
    void DeleteOnAction(ActionEvent event) throws SQLException {
        String productId = proid.getText();

        Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Are you sure , you want to delete this Product?", ButtonType.YES, ButtonType.NO);
        Optional<ButtonType> optionalButtonType = alert.showAndWait();

        if (optionalButtonType.isPresent() && optionalButtonType.get() == ButtonType.YES) {
            boolean isDeleted = productModel.deleteProduct(productId);
            if (isDeleted) {
                refreshPage();
                new Alert(Alert.AlertType.INFORMATION, "Product deleted....").show();
            } else {
                new Alert(Alert.AlertType.ERROR, "Failed to delete product.....!!").show();
            }
        }
    }

    // Go To Dashboard
    @FXML
    void GoToDashBoardOnAction(ActionEvent event) throws IOException {
        AnchorPane load = FXMLLoader.load(getClass().getResource("/View/Dashboard.fxml"));
        MainAnchorpane.getChildren().clear();
        MainAnchorpane.getChildren().add(load);
    }

    // Product On Mouse Clicked & Load Data
    @FXML
    void ProductOnMouseClicked(MouseEvent event) {
        ProductTM productTM = ProductTable.getSelectionModel().getSelectedItem();

        if (productTM != null) {
            proid.setText(productTM.getProductId());
            NameTextfield.setText(productTM.getName());
            PriceTextfield.setText(String.valueOf(productTM.getPrice()));
            InventoryidCombobox.setValue(productTM.getInventoryId());


            SaveButton.setDisable(true);
            DeleteButton.setDisable(false);
            UpdateButton.setDisable(false);
        }
    }

    // Reset
    @FXML
    void ResetOnAction(ActionEvent event) throws SQLException {
    refreshPage();
    }

    // Save
    @FXML
    void SaveOnAction(ActionEvent event) throws SQLException {
        String productId = proid.getText().trim();
        String name = NameTextfield.getText().trim();
        String priceString = PriceTextfield.getText().trim();
        String quantity = QtyTextfield.getText().trim();
        String inventoryId = InventoryidCombobox.getValue();

        if (inventoryId == null || inventoryId.isEmpty()) {
            new Alert(Alert.AlertType.ERROR, "Please select an inventory ID.").show();
            return;
        }

        // Validate using simpler regex
        String namePattern = "^[A-Za-z ]+$";
        String pricePattern = "^\\d+(\\.\\d{1,2})?$"; // e.g. 100 or 100.50
        String qtyPattern = "^[0-9]+$";

        boolean isValidName = name.matches(namePattern);
        boolean isValidPrice = priceString.matches(pricePattern);
        boolean isValidQuantity = quantity.matches(qtyPattern);

        if (!isValidName) NameTextfield.setStyle("-fx-border-color: red;");
        if (!isValidPrice) PriceTextfield.setStyle("-fx-border-color: red;");
        if (!isValidQuantity) QtyTextfield.setStyle("-fx-border-color: red;");

        if (!isValidName || !isValidPrice || !isValidQuantity) {
            new Alert(Alert.AlertType.ERROR, "Please fix validation errors.").show();
            return;
        }

        try {
            ProductDTO productDTO = new ProductDTO(
                    productId,
                    name,
                    Double.parseDouble(priceString),
                    quantity,
                    inventoryId
            );

            boolean isSaved = productModel.saveProduct(productDTO);

            if (isSaved) {
                refreshPage();
                new Alert(Alert.AlertType.INFORMATION, "Product saved successfully!").show();
            } else {
                new Alert(Alert.AlertType.ERROR, "Failed to save product!").show();
            }

        } catch (SQLException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Database Error: " + e.getMessage()).show();
        }
    }

    // Update
    @FXML
    void UpdateOnAction(ActionEvent event) throws SQLException {
        String productId = proid.getText().trim();
        String name = NameTextfield.getText().trim();
        String priceString = PriceTextfield.getText().trim();
        String quantity = QtyTextfield.getText().trim();
        String inventoryId = InventoryidCombobox.getValue();

        if (inventoryId == null || inventoryId.isEmpty()) {
            new Alert(Alert.AlertType.ERROR, "Please select an inventory ID.").show();
            return;
        }

        String namePattern = "^[A-Za-z ]+$";
        String pricePattern = "^\\d+(\\.\\d{1,2})?$";
        String qtyPattern = "^[0-9]+$";

        boolean isValidName = name.matches(namePattern);
        boolean isValidPrice = priceString.matches(pricePattern);
        boolean isValidQuantity = quantity.matches(qtyPattern);

        if (!isValidName) NameTextfield.setStyle("-fx-border-color: red;");
        if (!isValidPrice) PriceTextfield.setStyle("-fx-border-color: red;");
        if (!isValidQuantity) QtyTextfield.setStyle("-fx-border-color: red;");

        if (!isValidName || !isValidPrice || !isValidQuantity) {
            new Alert(Alert.AlertType.ERROR, "Please fix validation errors.").show();
            return;
        }

        try {
            ProductDTO productDTO = new ProductDTO(
                    productId,
                    name,
                    Double.parseDouble(priceString),
                    quantity,
                    inventoryId
            );

            boolean isUpdated = productModel.updateProduct(productDTO);

            if (isUpdated) {
                refreshPage();
                new Alert(Alert.AlertType.INFORMATION, "Product updated successfully!").show();
            } else {
                new Alert(Alert.AlertType.ERROR, "Failed to update product!").show();
            }

        } catch (SQLException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Database Error: " + e.getMessage()).show();
        }
    }
}
