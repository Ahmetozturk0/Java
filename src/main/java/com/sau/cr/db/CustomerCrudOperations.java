package com.sau.cr.db;

import com.sau.cr.dto.Customer;

import java.sql.*;
import java.util.Optional;

public class CustomerCrudOperations {
    static final String DB_URL = "jdbc:postgresql://localhost:5432/bankmanagement";
    static final String USER = "postgres";
    static final String PASS = "123987";

    // Get a customer by id
    public Optional<Customer> getCustomerById(int id) {
        Customer customer = null;
        try (Connection connection = DriverManager.getConnection(DB_URL, USER, PASS)) {
            Statement statement = connection.createStatement();
            String query = "SELECT * FROM customer WHERE id = " + id;
            ResultSet resultSet = statement.executeQuery(query);
            while (resultSet.next()) {
                customer = new Customer();
                customer.setId(resultSet.getInt("id"));
                customer.setName(resultSet.getString("name"));
                customer.setAddress(resultSet.getString("address"));
            }
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        if (customer != null)
            return Optional.of(customer);
        else
            return Optional.empty();
    }

    // Insert a customer
    public int insertCustomer(Customer customer) {
        int result = 0;
        try (Connection connection = DriverManager.getConnection(DB_URL, USER, PASS)) {
            Statement statement = connection.createStatement();
            if(getCustomerById(customer.getId()).isPresent()) {
                result = -1;
            } else {
                String query = "INSERT INTO customer (id, name, address) VALUES (" +
                        customer.getId() + ", '" + customer.getName() + "', '" + customer.getAddress() + "');";
                result = statement.executeUpdate(query);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return result;
    }

    // Delete a customer by id
    public int deleteCustomerById(int id) {
        int result = 0;
        try (Connection connection = DriverManager.getConnection(DB_URL, USER, PASS)) {
            Statement statement = connection.createStatement();
            String query = "DELETE FROM customer WHERE id = " + id;
            result = statement.executeUpdate(query);
        } catch (Exception e){
            throw new RuntimeException(e);
        }
        return result;
    }

    // Update a customer
    public int updateCustomer(Customer customer) {
        int result = 0;
        try (Connection connection = DriverManager.getConnection(DB_URL, USER, PASS)) {
            Statement statement = connection.createStatement();
            if(getCustomerById(customer.getId()).isPresent()) {
                String query = "UPDATE customer SET " +
                        "name = '" + customer.getName() + "', " +
                        "address = '" + customer.getAddress() + "' WHERE id = " + customer.getId() + ";";
                result = statement.executeUpdate(query);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return result;
    }
}
