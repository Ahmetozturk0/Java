package com.sau.cr.controller;

import com.sau.cr.db.AccountCrudOperations;
import com.sau.cr.dto.Account;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.util.List;
import java.util.Optional;

public class AccountController {

    @FXML
    private TextField accountIdField;

    @FXML
    private TextField customerIdField;

    @FXML
    private TextField accountNumberField;

    @FXML
    private TextField balanceField;

    @FXML
    private TableView<Account> accountTable;

    private AccountCrudOperations crudOperations = new AccountCrudOperations();

    @FXML
    public void createAccount() {
        try {
            if (customerIdField.getText().isEmpty() || accountNumberField.getText().isEmpty()) {
                showAlert("Hata", "Müşteri ID ve Hesap Numarası gereklidir!");
                return;
            }

            Account account = new Account();
            account.setCustomerId(Integer.parseInt(customerIdField.getText()));
            account.setAccountNumber(accountNumberField.getText());
            account.setBalance(balanceField.getText().isEmpty() ? 0 : Double.parseDouble(balanceField.getText()));

            int result = crudOperations.insertAccount(account);
            if (result > 0) {
                showAlert("Başarılı", "Hesap açıldı!");
                clearFields();
                loadCustomerAccounts();
            }
        } catch (NumberFormatException e) {
            showAlert("Hata", "Müşteri ID bir sayı olmalıdır!");
        }
    }

    @FXML
    public void updateAccount() {
        try {
            if (accountIdField.getText().isEmpty()) {
                showAlert("Hata", "Hesap ID gereklidir!");
                return;
            }

            Account account = new Account();
            account.setId(Integer.parseInt(accountIdField.getText()));
            account.setCustomerId(Integer.parseInt(customerIdField.getText()));
            account.setAccountNumber(accountNumberField.getText());
            account.setBalance(balanceField.getText().isEmpty() ? 0 : Double.parseDouble(balanceField.getText()));

            int result = crudOperations.updateAccount(account);
            if (result > 0) {
                showAlert("Başarılı", "Hesap güncellendi!");
                clearFields();
                loadCustomerAccounts();
            } else {
                showAlert("Hata", "Hesap bulunamadı!");
            }
        } catch (NumberFormatException e) {
            showAlert("Hata", "Sayı formatı hatalı!");
        }
    }

    @FXML
    public void deleteAccount() {
        try {
            if (accountIdField.getText().isEmpty()) {
                showAlert("Hata", "Hesap ID gereklidir!");
                return;
            }

            int id = Integer.parseInt(accountIdField.getText());
            int result = crudOperations.deleteAccountById(id);
            if (result > 0) {
                showAlert("Başarılı", "Hesap silindi!");
                clearFields();
                loadCustomerAccounts();
            } else {
                showAlert("Hata", "Hesap bulunamadı!");
            }
        } catch (NumberFormatException e) {
            showAlert("Hata", "Hesap ID bir sayı olmalıdır!");
        }
    }

    @FXML
    public void searchCustomerAccounts() {
        try {
            if (customerIdField.getText().isEmpty()) {
                showAlert("Hata", "Müşteri ID gereklidir!");
                return;
            }

            int customerId = Integer.parseInt(customerIdField.getText());
            loadCustomerAccounts();
        } catch (NumberFormatException e) {
            showAlert("Hata", "Müşteri ID bir sayı olmalıdır!");
        }
    }

    @FXML
    public void initialize() {
        loadCustomerAccounts();
    }

    private void loadCustomerAccounts() {
        if (customerIdField.getText().isEmpty()) {
            accountTable.getItems().clear();
            return;
        }

        try {
            int customerId = Integer.parseInt(customerIdField.getText());
            List<Account> accounts = crudOperations.getAccountsByCustomerId(customerId);
            accountTable.getItems().setAll(accounts);
        } catch (NumberFormatException e) {
            // Hata sessizce geç
        }
    }

    private void clearFields() {
        accountIdField.setText("");
        customerIdField.setText("");
        accountNumberField.setText("");
        balanceField.setText("");
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
