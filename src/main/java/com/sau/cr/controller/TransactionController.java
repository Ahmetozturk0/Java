package com.sau.cr.controller;

import com.sau.cr.db.TransactionCrudOperations;
import com.sau.cr.dto.Transaction;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.time.LocalDateTime;
import java.util.List;

public class TransactionController {

    @FXML
    private TextField transactionIdField;

    @FXML
    private TextField accountIdField;

    @FXML
    private ComboBox<String> transactionTypeCombo;

    @FXML
    private TextField amountField;

    @FXML
    private TextField descriptionField;

    @FXML
    private TableView<Transaction> transactionTable;

    private TransactionCrudOperations crudOperations = new TransactionCrudOperations();

    @FXML
    public void addTransaction() {
        try {
            if (accountIdField.getText().isEmpty() || amountField.getText().isEmpty()) {
                showAlert("Hata", "Hesap ID ve Tutar gereklidir!");
                return;
            }

            Transaction transaction = new Transaction();
            transaction.setAccountId(Integer.parseInt(accountIdField.getText()));
            transaction.setTransactionType(transactionTypeCombo.getValue() != null ? transactionTypeCombo.getValue() : "Para Yatırma");
            transaction.setAmount(Double.parseDouble(amountField.getText()));
            transaction.setTransactionDate(LocalDateTime.now());
            transaction.setDescription(descriptionField.getText());

            int result = crudOperations.insertTransaction(transaction);
            if (result > 0) {
                showAlert("Başarılı", "İşlem eklendi!");
                clearFields();
                loadTransactions();
            }
        } catch (NumberFormatException e) {
            showAlert("Hata", "Sayı formatı hatalı!");
        }
    }

    @FXML
    public void searchTransactions() {
        try {
            if (accountIdField.getText().isEmpty()) {
                showAlert("Hata", "Hesap ID gereklidir!");
                return;
            }

            loadTransactions();
        } catch (NumberFormatException e) {
            showAlert("Hata", "Hesap ID bir sayı olmalıdır!");
        }
    }

    @FXML
    public void deleteTransaction() {
        try {
            if (transactionIdField.getText().isEmpty()) {
                showAlert("Hata", "İşlem ID gereklidir!");
                return;
            }

            int id = Integer.parseInt(transactionIdField.getText());
            int result = crudOperations.deleteTransactionById(id);
            if (result > 0) {
                showAlert("Başarılı", "İşlem silindi!");
                clearFields();
                loadTransactions();
            } else {
                showAlert("Hata", "İşlem bulunamadı!");
            }
        } catch (NumberFormatException e) {
            showAlert("Hata", "İşlem ID bir sayı olmalıdır!");
        }
    }

    @FXML
    public void initialize() {
        transactionTypeCombo.setItems(FXCollections.observableArrayList("Para Yatırma", "Para Çekme", "Transferi"));
        transactionTypeCombo.setValue("Para Yatırma");
        loadTransactions();
    }

    private void loadTransactions() {
        if (accountIdField.getText().isEmpty()) {
            transactionTable.getItems().clear();
            return;
        }

        try {
            int accountId = Integer.parseInt(accountIdField.getText());
            List<Transaction> transactions = crudOperations.getTransactionsByAccountId(accountId);
            transactionTable.getItems().setAll(transactions);
        } catch (NumberFormatException e) {
            // Hata sessizce geç
        }
    }

    private void clearFields() {
        transactionIdField.setText("");
        accountIdField.setText("");
        amountField.setText("");
        descriptionField.setText("");
        transactionTypeCombo.setValue("Para Yatırma");
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
