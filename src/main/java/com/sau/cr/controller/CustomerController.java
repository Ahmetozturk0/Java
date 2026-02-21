package com.sau.cr.controller;

import com.sau.cr.db.CustomerCrudOperations;
import com.sau.cr.dto.Customer;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.util.Optional;

public class CustomerController {

    @FXML
    private TextField customerIdField;

    @FXML
    private TextField customerNameField;

    @FXML
    private TextField customerAddressField;

    @FXML
    private TableView<Customer> customerTable;

    private CustomerCrudOperations crudOperations = new CustomerCrudOperations();

    @FXML
    public void addCustomer() {
        try {
            if (customerIdField.getText().isEmpty() || customerNameField.getText().isEmpty()) {
                showAlert("Hata", "Müşteri ID ve Adı gereklidir!");
                return;
            }

            Customer customer = new Customer();
            customer.setId(Integer.parseInt(customerIdField.getText()));
            customer.setName(customerNameField.getText());
            customer.setAddress(customerAddressField.getText());

            int result = crudOperations.insertCustomer(customer);
            if (result > 0) {
                showAlert("Başarılı", "Müşteri eklendi!");
                clearFields();
                loadAllCustomers();
            } else if (result == -1) {
                showAlert("Hata", "Bu ID zaten mevcut!");
            }
        } catch (NumberFormatException e) {
            showAlert("Hata", "ID bir sayı olmalıdır!");
        }
    }

    @FXML
    public void updateCustomer() {
        try {
            if (customerIdField.getText().isEmpty()) {
                showAlert("Hata", "Müşteri ID gereklidir!");
                return;
            }

            Customer customer = new Customer();
            customer.setId(Integer.parseInt(customerIdField.getText()));
            customer.setName(customerNameField.getText());
            customer.setAddress(customerAddressField.getText());

            int result = crudOperations.updateCustomer(customer);
            if (result > 0) {
                showAlert("Başarılı", "Müşteri güncellendi!");
                clearFields();
                loadAllCustomers();
            } else {
                showAlert("Hata", "Müşteri bulunamadı!");
            }
        } catch (NumberFormatException e) {
            showAlert("Hata", "ID bir sayı olmalıdır!");
        }
    }

    @FXML
    public void deleteCustomer() {
        try {
            if (customerIdField.getText().isEmpty()) {
                showAlert("Hata", "Müşteri ID gereklidir!");
                return;
            }

            int id = Integer.parseInt(customerIdField.getText());
            int result = crudOperations.deleteCustomerById(id);
            if (result > 0) {
                showAlert("Başarılı", "Müşteri silindi!");
                clearFields();
                loadAllCustomers();
            } else {
                showAlert("Hata", "Müşteri bulunamadı!");
            }
        } catch (NumberFormatException e) {
            showAlert("Hata", "ID bir sayı olmalıdır!");
        }
    }

    @FXML
    public void searchCustomer() {
        try {
            if (customerIdField.getText().isEmpty()) {
                showAlert("Hata", "Müşteri ID gereklidir!");
                return;
            }

            int id = Integer.parseInt(customerIdField.getText());
            Optional<Customer> customer = crudOperations.getCustomerById(id);
            if (customer.isPresent()) {
                Customer c = customer.get();
                customerIdField.setText(String.valueOf(c.getId()));
                customerNameField.setText(c.getName());
                customerAddressField.setText(c.getAddress());
            } else {
                showAlert("Hata", "Müşteri bulunamadı!");
            }
        } catch (NumberFormatException e) {
            showAlert("Hata", "ID bir sayı olmalıdır!");
        }
    }

    @FXML
    public void initialize() {
        loadAllCustomers();
    }

    private void loadAllCustomers() {
        customerTable.getItems().clear();
    }

    private void clearFields() {
        customerIdField.setText("");
        customerNameField.setText("");
        customerAddressField.setText("");
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
