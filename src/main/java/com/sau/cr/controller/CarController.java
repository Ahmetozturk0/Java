package com.sau.cr.controller;

import com.sau.cr.db.CarCrudOperations;
import com.sau.cr.dto.Car;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

import java.util.Optional;


public class CarController {

    @FXML
    private TextField brand;

    @FXML
    private TextField carId;

    @FXML
    private Button clearCar;

    @FXML
    private Button close;

    @FXML
    private Button deleteCar;

    @FXML
    private Button getCar;

    @FXML
    private TextField model;

    @FXML
    private TextField plate;

    @FXML
    private Button saveCar;

    @FXML
    void clearCar(ActionEvent event) {
        carId.setText("");
        brand.setText("");
        model.setText("");
        plate.setText("");
    }

    @FXML
    public void close(ActionEvent event) {
        Platform.exit();
    }

    @FXML
    void deleteCar(ActionEvent event) {
        checkId(carId.getText(), event);
        CarCrudOperations crudOperations = new CarCrudOperations();
        int id = Integer.parseInt(carId.getText());
        int result = crudOperations.deleteCarById(id);
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Success");
        alert.setHeaderText("Car with id " + carId.getText() + " deleted");
        alert.showAndWait();
        clearCar(event);
    }

    @FXML
    void getCar(ActionEvent event) {
        checkId(carId.getText(), event);
        CarCrudOperations crudOperations = new CarCrudOperations();
        int id = Integer.parseInt(carId.getText());
        Optional<Car> car = crudOperations.getCarById(id);
        if(car.isPresent()){
            carId.setText(Integer.toString(car.get().getId()));
            brand.setText(car.get().getBrand());
            model.setText(car.get().getModel());
            plate.setText(car.get().getPlate());
        } else {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText("Car with id " + id + " not found");
            alert.showAndWait();
        }
    }

    @FXML
    void saveCar(ActionEvent event) {
        checkId(carId.getText(), event);
        Car car = new Car();
        car.setBrand(brand.getText());
        car.setModel(model.getText());
        car.setPlate(plate.getText());
        car.setId(Integer.parseInt(carId.getText()));
        CarCrudOperations crudOperations = new CarCrudOperations();
        int res = crudOperations.insertCarById(car);
        if(res > 0){
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Success");
            alert.setHeaderText("Car with id " + carId.getText() + " saved");
            alert.showAndWait();
        } else if(res == -1){
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText("There another car with id: " + carId.getText());
            alert.showAndWait();
        } else {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText("Error on save car!");
            alert.showAndWait();
        }
    }

    @FXML
    void updateCar(ActionEvent event) {
        checkId(carId.getText(), event);
        Car car = new Car();
        car.setBrand(brand.getText());
        car.setModel(model.getText());
        car.setPlate(plate.getText());
        car.setId(Integer.parseInt(carId.getText()));
        CarCrudOperations crudOperations = new CarCrudOperations();
        int res = crudOperations.updateCarById(car);
        if(res > 0){
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Success");
            alert.setHeaderText("Car with id " + carId.getText() + " id updated");
            alert.showAndWait();
        } else {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText("Error on update car!");
            alert.showAndWait();
        }
    }

    // Utility
    public void checkId(String id, ActionEvent event) {
        if (id.isEmpty() || Integer.parseInt(id) <= 0) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText("Id is wrong!");
            alert.showAndWait();
            clearCar(event);
        }
    }
}