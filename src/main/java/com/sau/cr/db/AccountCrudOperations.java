package com.sau.cr.db;

import com.sau.cr.dto.Account;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class AccountCrudOperations {
    static final String DB_URL = "jdbc:postgresql://localhost:5432/bankmanagement";
    static final String USER = "postgres";
    static final String PASS = "123987";

    public Optional<Account> getAccountById(int id) {
        Account account = null;
        try (Connection connection = DriverManager.getConnection(DB_URL, USER, PASS)) {
            Statement statement = connection.createStatement();
            String query = "SELECT * FROM account WHERE id = " + id;
            ResultSet resultSet = statement.executeQuery(query);
            while (resultSet.next()) {
                account = new Account();
                account.setId(resultSet.getInt("id"));
                account.setCustomerId(resultSet.getInt("customer_id"));
                account.setAccountNumber(resultSet.getString("account_number"));
                account.setBalance(resultSet.getDouble("balance"));
            }
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return account != null ? Optional.of(account) : Optional.empty();
    }

    public List<Account> getAccountsByCustomerId(int customerId) {
        List<Account> accounts = new ArrayList<>();
        try (Connection connection = DriverManager.getConnection(DB_URL, USER, PASS)) {
            Statement statement = connection.createStatement();
            String query = "SELECT * FROM account WHERE customer_id = " + customerId;
            ResultSet resultSet = statement.executeQuery(query);
            while (resultSet.next()) {
                Account account = new Account();
                account.setId(resultSet.getInt("id"));
                account.setCustomerId(resultSet.getInt("customer_id"));
                account.setAccountNumber(resultSet.getString("account_number"));
                account.setBalance(resultSet.getDouble("balance"));
                accounts.add(account);
            }
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return accounts;
    }

    public int insertAccount(Account account) {
        int result = 0;
        try (Connection connection = DriverManager.getConnection(DB_URL, USER, PASS)) {
            Statement statement = connection.createStatement();
            String query = "INSERT INTO account (customer_id, account_number, balance) " +
                    "VALUES (" + account.getCustomerId() + ", '" + account.getAccountNumber() + "', " +
                    account.getBalance() + ");";
            result = statement.executeUpdate(query);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return result;
    }

    public int deleteAccountById(int id) {
        int result = 0;
        try (Connection connection = DriverManager.getConnection(DB_URL, USER, PASS)) {
            Statement statement = connection.createStatement();
            String query = "DELETE FROM account WHERE id = " + id;
            result = statement.executeUpdate(query);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return result;
    }

    public int updateAccount(Account account) {
        int result = 0;
        try (Connection connection = DriverManager.getConnection(DB_URL, USER, PASS)) {
            Statement statement = connection.createStatement();
            if (getAccountById(account.getId()).isPresent()) {
                String query = "UPDATE account SET " +
                        "customer_id = " + account.getCustomerId() + ", " +
                        "account_number = '" + account.getAccountNumber() + "', " +
                        "balance = " + account.getBalance() + " " +
                        "WHERE id = " + account.getId() + ";";
                result = statement.executeUpdate(query);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return result;
    }
}
