package com.example.demo;

import javafx.scene.control.Alert;

public class AlertUtil {

    public static void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null); // Optional, to match ExitHandler
        alert.setContentText(message);
        alert.showAndWait();
    }

    public static void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null); // You can modify this as needed
        alert.setContentText(message);
        alert.showAndWait();
    }
}
