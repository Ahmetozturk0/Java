package com.sau.cr.db;

import com.sau.cr.dto.Transaction;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class TransactionCrudOperations {
    static final String DB_URL = "jdbc:postgresql://localhost:5432/bankmanagement";
    static final String USER = "postgres";
    static final String PASS = "123987";

    public Optional<Transaction> getTransactionById(int id) {
        Transaction transaction = null;
        try (Connection connection = DriverManager.getConnection(DB_URL, USER, PASS)) {
            Statement statement = connection.createStatement();
            String query = "SELECT * FROM transaction WHERE id = " + id;
            ResultSet resultSet = statement.executeQuery(query);
            while (resultSet.next()) {
                transaction = new Transaction();
                transaction.setId(resultSet.getInt("id"));
                transaction.setAccountId(resultSet.getInt("account_id"));
                transaction.setTransactionType(resultSet.getString("transaction_type"));
                transaction.setAmount(resultSet.getDouble("amount"));
                transaction.setTransactionDate(resultSet.getTimestamp("transaction_date").toLocalDateTime());
                transaction.setDescription(resultSet.getString("description"));
            }
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return transaction != null ? Optional.of(transaction) : Optional.empty();
    }

    public List<Transaction> getTransactionsByAccountId(int accountId) {
        List<Transaction> transactions = new ArrayList<>();
        try (Connection connection = DriverManager.getConnection(DB_URL, USER, PASS)) {
            Statement statement = connection.createStatement();
            String query = "SELECT * FROM transaction WHERE account_id = " + accountId + " ORDER BY transaction_date DESC";
            ResultSet resultSet = statement.executeQuery(query);
            while (resultSet.next()) {
                Transaction transaction = new Transaction();
                transaction.setId(resultSet.getInt("id"));
                transaction.setAccountId(resultSet.getInt("account_id"));
                transaction.setTransactionType(resultSet.getString("transaction_type"));
                transaction.setAmount(resultSet.getDouble("amount"));
                transaction.setTransactionDate(resultSet.getTimestamp("transaction_date").toLocalDateTime());
                transaction.setDescription(resultSet.getString("description"));
                transactions.add(transaction);
            }
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return transactions;
    }

    public int insertTransaction(Transaction transaction) {
        int result = 0;
        try (Connection connection = DriverManager.getConnection(DB_URL, USER, PASS)) {
            Statement statement = connection.createStatement();
            String query = "INSERT INTO transaction (account_id, transaction_type, amount, transaction_date, description) " +
                    "VALUES (" + transaction.getAccountId() + ", '" + transaction.getTransactionType() + "', " +
                    transaction.getAmount() + ", '" + Timestamp.valueOf(transaction.getTransactionDate()) + "', '" +
                    transaction.getDescription() + "');";
            result = statement.executeUpdate(query);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return result;
    }

    public int deleteTransactionById(int id) {
        int result = 0;
        try (Connection connection = DriverManager.getConnection(DB_URL, USER, PASS)) {
            Statement statement = connection.createStatement();
            String query = "DELETE FROM transaction WHERE id = " + id;
            result = statement.executeUpdate(query);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return result;
    }
}
