package com.sau.cr.db;
import com.sau.cr.dto.Car;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.*;
import java.util.Optional;

public class CarCrudOperations {
    static final String DB_URL = "jdbc:postgresql://localhost:5432/bankmanagement";
    static final String USER = "postgres";
    static final String PASS = "123987";

    // Get a car by id
    public Optional<Car> getCarById(int id) {
        Car car = null;
        try (Connection connection = DriverManager.getConnection(DB_URL, USER, PASS)) {
            Statement statement = connection.createStatement();
            String query = "SELECT * FROM car WHERE id = " + id;
            ResultSet resultSet = statement.executeQuery(query);
            while (resultSet.next()) {
                car = new Car();
                car.setId(resultSet.getInt("id"));
                car.setBrand(resultSet.getString("brand"));
                car.setModel(resultSet.getString("model"));
                car.setPlate(resultSet.getString("plate"));
            }
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        if (car != null)
            return Optional.of(car);
        else
            return Optional.empty();
    }

    // Insert a car by id
    public int insertCarById(Car car) {
        int result = 0;
        try (Connection connection = DriverManager.getConnection(DB_URL, USER, PASS)) {
            Statement statement = connection.createStatement();
            String params = car.getId() + ", \'" + car.getBrand() + "\',\'" + car.getModel() + "\',\'" + car.getPlate() + "\'";
            // Check if there exist a record on that id
            if(getCarById(car.getId()).isPresent()) {
                result = -1;
            } else {
                String query = "INSERT INTO car (id, brand, model, plate) VALUES (" + params + ");";
                result = statement.executeUpdate(query);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return result;
    }

    // Delete a car by id
    public int deleteCarById(int id) {
        int result = 0;
        try (Connection connection = DriverManager.getConnection(DB_URL, USER, PASS)) {
            Statement statement = connection.createStatement();
            String query = "DELETE FROM car WHERE id = " + id;
            result = statement.executeUpdate(query);
        } catch (Exception e){
            throw new RuntimeException(e);
        }
        return result;
    }

    // Update a car by id
    public int updateCarById(Car car) {
        int result = 0;
        try (Connection connection = DriverManager.getConnection(DB_URL, USER, PASS)) {
            Statement statement = connection.createStatement();
            String params = car.getId() + ", \'" + car.getBrand() + "\',\'" + car.getModel() + "\',\'" + car.getPlate() + "\'";
            // Check if there exist a record on that id
            if(getCarById(car.getId()).isPresent()) {
                String query = "UPDATE car SET " +
                        "brand =  \'" + car.getBrand() +"\', " +
                        "model = \'" + car.getModel() + "\', " +
                        "plate = \'" + car.getPlate() + "\' WHERE id = " + car.getId() + ";";
                //System.out.printf("Query: " + query);
                result = statement.executeUpdate(query);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return result;
    }
}
