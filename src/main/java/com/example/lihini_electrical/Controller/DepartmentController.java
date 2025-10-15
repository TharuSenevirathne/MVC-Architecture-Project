package com.example.lihini_electrical.Controller;

import com.example.lihini_electrical.DTO.DepartmentDTO;
import com.example.lihini_electrical.DTO.EmployeeDTO;
import com.example.lihini_electrical.DTO.TM.DepartmentTM;
import com.example.lihini_electrical.Model.DepartmentModel;
import com.example.lihini_electrical.Model.EmployeeModel;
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
import java.util.List;
import java.util.Optional;
import java.util.ResourceBundle;

public class DepartmentController implements Initializable {

    @FXML
    private AnchorPane MainAnchorpane;

    @FXML
    private ImageView LogoImageview;

    @FXML
    private ImageView MainImageview;

    @FXML
    private Label DepartmentidLabel;

    @FXML
    private Label depid;

    @FXML
    private Label Employeename;

    @FXML
    private Label EmployeenameLabel;

    @FXML
    private Label CustomeridLabel;

    @FXML
    private Label EmployeeidLabel;

    @FXML
    private Label NameLabel;

    @FXML
    private Label TitleLabel;

    @FXML
    private Label customerid;

    @FXML
    private TextField NameTextfield;

    @FXML
    private Button ResetButton;

    @FXML
    private Button SaveButton;

    @FXML
    private Button GoToDashboardButton;

    @FXML
    private Button UpdateButton;

    @FXML
    private Button DeleteButton;

    @FXML
    private ComboBox<String > empidComboBox;

    @FXML
    private TableView<DepartmentTM> DepartmentTable;

    @FXML
    private TableColumn<DepartmentTM, String> depidColumn;

    @FXML
    private TableColumn<DepartmentTM, String> empidColumn;

    @FXML
    private TableColumn<DepartmentTM, String> nameColumn;

    // Instances of Models
    private final DepartmentModel departmentModel = new DepartmentModel();
    private final EmployeeModel employeeModel = new EmployeeModel();

    // Initialize the table columns
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        depidColumn.setCellValueFactory(new PropertyValueFactory<>("departmentid"));
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        empidColumn.setCellValueFactory(new PropertyValueFactory<>("employeeid"));

        try {
            refreshPage();
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Failed to load Department id.").show();
        }
    }

    // Refresh the page
    private void refreshPage() throws SQLException {
        loadNextDepartmentId();
        loadTableData();
        loadEmployeeIds();

        SaveButton.setDisable(false);
        UpdateButton.setDisable(true);
        DeleteButton.setDisable(true);

        NameTextfield.setText(" ");
        empidComboBox.getSelectionModel().clearSelection();
    }

    // Load employee ids
    private void loadEmployeeIds() throws SQLException {
        ArrayList<String> employeeIds = employeeModel.getAllEmployeeIds();
        ObservableList<String> observableList = FXCollections.observableArrayList();
        observableList.addAll(employeeIds);
        empidComboBox.setItems(observableList);
    }

    // Load table data
    private void loadTableData() throws SQLException {
        ArrayList<DepartmentDTO> departmentDTOS = departmentModel.getAllDepartments();

        ObservableList<DepartmentTM> departmentTMS = FXCollections.observableArrayList();

        for (DepartmentDTO departmentDTO : departmentDTOS) {
            DepartmentTM departmentTM = new DepartmentTM(
                    departmentDTO.getDepartmentid(),
                    departmentDTO.getName(),
                    departmentDTO.getEmployeeid());

            departmentTMS.add(departmentTM);
        }
        DepartmentTable.setItems(departmentTMS);
    }

    // Load next department id
    private void loadNextDepartmentId() throws SQLException {
        String nextDepartmentId = departmentModel.getNextDepartmentId();
        depid.setText(nextDepartmentId);
    }

    // Delete department
    @FXML
    void DeleteOnAction(ActionEvent event) throws SQLException {
        String departmentId = depid.getText();

        Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Are you sure , you want to delete this Department?", ButtonType.YES, ButtonType.NO);
        Optional<ButtonType> optionalButtonType = alert.showAndWait();

        if (optionalButtonType.isPresent() && optionalButtonType.get() == ButtonType.YES) {
            boolean isDeleted = departmentModel.deleteDepartment(departmentId);
            if (isDeleted) {
                refreshPage();
                new Alert(Alert.AlertType.INFORMATION, "Department deleted....").show();
            } else {
                new Alert(Alert.AlertType.ERROR, "Failed to delete department.....!!").show();
            }
        }
    }

    // Update department
    @FXML
    void DepartmentOnMouseClicked(MouseEvent event) {
        DepartmentTM departmentTM = DepartmentTable.getSelectionModel().getSelectedItem();

        if (departmentTM != null) {
            depid.setText(departmentTM.getDepartmentid());
            NameTextfield.setText(departmentTM.getName());
            empidComboBox.getId();

            SaveButton.setDisable(true);
            DeleteButton.setDisable(false);
            UpdateButton.setDisable(false);

        }
    }

    // Employee id on action & load employee name
    @FXML
    void EmployeeidOnAction(ActionEvent event) throws SQLException {
        String selectedEmployeeId = empidComboBox.getSelectionModel().getSelectedItem();
        EmployeeDTO employeeDTO = employeeModel.findById(selectedEmployeeId);

        if (employeeDTO != null) {

            Employeename.setText(employeeDTO.getName());

        }
    }

    // Go to dashboard
    @FXML
    void GoToDashboardOnAction(ActionEvent event) throws IOException {
    AnchorPane load = FXMLLoader.load(getClass().getResource("/View/Dashboard.fxml"));
    MainAnchorpane.getChildren().clear();
    MainAnchorpane.getChildren().add(load);
    }

    // Reset
    @FXML
    void REsetOnAction(ActionEvent event) throws SQLException {
    refreshPage();
    }

    // Save department
    @FXML
    void SaveOnAction(ActionEvent event) throws SQLException {
        String departmentId = depid.getText();
        String name = NameTextfield.getText();
        String employeeId = empidComboBox.getSelectionModel().getSelectedItem();

        NameTextfield.setStyle(NameTextfield.getStyle() + ";-fx-border-color: #7367F0;");

        String namePattern = "^[A-Za-z ]+$";

        boolean isValidName = name.matches(namePattern);

        if (!isValidName) {
            System.out.println(NameTextfield.getStyle());
            NameTextfield.setStyle(NameTextfield.getStyle() + ";-fx-border-color: red;");
            System.out.println("Invalid name..!!");
        }

        if (isValidName) {
            DepartmentDTO departmentDTO = new DepartmentDTO(
                    departmentId,
                    name,
                    employeeId
            );

            boolean isSaved = departmentModel.saveDepartment(departmentDTO);

            if (isSaved) {
                refreshPage();
                new Alert(Alert.AlertType.INFORMATION, "Department saved....").show();
            } else {
                new Alert(Alert.AlertType.ERROR, "Failed to save department....!!").show();
            }
        }
    }

    // Update department
    @FXML
    void UpdateOnAction(ActionEvent event) throws SQLException {
        String departmentId = depid.getText();
        String name = NameTextfield.getText();
        String employeeId = empidComboBox.getSelectionModel().getSelectedItem();

        NameTextfield.setStyle(NameTextfield.getStyle() + ";-fx-border-color: #7367F0;");

        String namePattern = "^[A-Za-z ]+$";

        boolean isValidName = name.matches(namePattern);

        if (!isValidName) {
            System.out.println(NameTextfield.getStyle());
            NameTextfield.setStyle(NameTextfield.getStyle() + ";-fx-border-color: red;");
            System.out.println("Invalid name..!!");
        }

        if (isValidName) {
            DepartmentDTO departmentDTO = new DepartmentDTO(
                    departmentId,
                    name,
                    employeeId
            );

            boolean isUpdated = departmentModel.updateDepartment(departmentDTO);

            if (isUpdated) {
                refreshPage();
                new Alert(Alert.AlertType.INFORMATION, "Department updated....").show();
            } else {
                new Alert(Alert.AlertType.ERROR, "Failed to update department....!!").show();
            }
        }
    }
}
