package com.sau.cr.controller;

import javafx.fxml.FXML;
import javafx.scene.control.TabPane;

public class MainController {

    @FXML
    private TabPane mainTabPane;

    @FXML
    public void initialize() {
        // İlk tab (Müşteri Yönetimi) otomatik olarak seçili olur
        if (mainTabPane != null && !mainTabPane.getTabs().isEmpty()) {
            mainTabPane.getSelectionModel().selectFirst();
        }
    }
}
