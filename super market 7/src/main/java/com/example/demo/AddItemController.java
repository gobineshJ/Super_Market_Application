package com.example.demo;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.FileChooser;
import java.io.*;

public class AddItemController {
    // UI elements linked from FXML
    @FXML
    public TextField itemCodeField;
    @FXML
    public TextField itemNameField;
    @FXML
    public TextField itemBrandField;
    @FXML
    public TextField priceField;
    @FXML
    public TextField quantityField;
    @FXML
    public ComboBox<String> categoryCombo;
    @FXML
    public DatePicker datePicker;

    // Stores the selected image file
    public File selectedImage;

    private static  String FILE_PATH = "C:\\Users\\USER\\OneDrive\\Desktop\\super market 7\\src\\main\\resources\\com\\example\\demo\\supermarket_items.csv";

    @FXML
    public void initialize() {
        categoryCombo.getItems().addAll("Beverages", "Dairy", "Pantry Items", "Vegetables", "Snacks", "Electronics", "Stationery");
    }

    // Handles the Save button click: validates and saves the item to CSV
    @FXML
    public void handleSave() {
        String code = itemCodeField.getText().trim();
        String name = itemNameField.getText().trim();
        String brand = itemBrandField.getText().trim();
        String price = priceField.getText().trim();
        String quantity = quantityField.getText().trim();
        String category = categoryCombo.getValue();
        String date = (datePicker.getValue() != null) ? datePicker.getValue().toString() : "";
        String imagePath = (selectedImage != null) ? selectedImage.getAbsolutePath() : "";

        // Basic required fields check
        if (code.isEmpty() || name.isEmpty() || price.isEmpty() || quantity.isEmpty()
                || category == null || date.isEmpty() || imagePath.isEmpty()) {
            AlertUtil.showAlert("Validation Error", "Please fill all required fields.");
            return;
        }

        // Validate price and quantity are valid numbers
        double priceValue;
        int quantityValue;

        try {
            priceValue = Double.parseDouble(price);
        } catch (NumberFormatException e) {
            AlertUtil.showAlert("Invalid Input", "Price must be a valid number (e.g., 45.00).");
            return;
        }

        try {
            quantityValue = Integer.parseInt(quantity);
        } catch (NumberFormatException e) {
            AlertUtil.showAlert("Invalid Input", "Quantity must be a valid whole number.");
            return;
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH, true))) {
            // Save with threshold = 100
            String line = String.join(",", code, name, brand, String.valueOf(priceValue), String.valueOf(quantityValue), category, date, imagePath, "100");
            writer.write(line);
            writer.newLine();
        } catch (IOException e) {
            AlertUtil.showAlert("Error", "Error saving item.");
            return;
        }

        AlertUtil.showAlert("Success", "Item added successfully.");
        handleClear();
    }

    @FXML
     public void handleClear() {
        itemCodeField.clear();
        itemNameField.clear();
        itemBrandField.clear();
        priceField.clear();
        quantityField.clear();
        categoryCombo.getSelectionModel().clearSelection();
        datePicker.setValue(null);
        selectedImage = null;
    }

    @FXML
     public void handleChooseFile() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Choose Image");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Image Files", "*.jpg", "*.png"));
        selectedImage = fileChooser.showOpenDialog(null);
    }

    // Scene switching methods
    public void switchTohome(ActionEvent event) throws IOException {
        SceneNavigator.switchScene(event, "home.fxml", 1300, 666);
    }

    public void switchToadd_item(ActionEvent event) throws IOException {
        SceneNavigator.switchScene(event, "add_item.fxml", 1300, 666);
    }

    public void switchToview_item(ActionEvent event) throws IOException {
        SceneNavigator.switchScene(event, "view_item.fxml", 1300, 666);
    }

    public void switchTodelete_item(ActionEvent event) throws IOException {
        SceneNavigator.switchScene(event, "delete_item.fxml", 1300, 666);
    }

    public void switchToupdate_item(ActionEvent event) throws IOException {
        SceneNavigator.switchScene(event, "update_item.fxml", 1300, 666);
    }

    public void switchToselect_dealers(ActionEvent event) throws IOException {
        SceneNavigator.switchScene(event, "select_dealers.fxml", 1300, 666);
    }

    @FXML
    private void handleExit(ActionEvent event) {
        ExitHandler.exitApplication();
    }
}
