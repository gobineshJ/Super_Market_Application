package com.example.demo;

import com.example.demo.AlertUtil;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.FileChooser;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.Scanner;

public class UpdateItemController {
    // UI fields connected from FXML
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
    @FXML
    public Button chooseFileBtn;
    public File selectedImage;

    @FXML
    public void initialize() {
        categoryCombo.getItems().addAll("Beverages", "Dairy", "Pantry Items", "Vegetables", "Electronics", "Stationery");
    }

    public static String FILE_PATH = "C:\\Users\\USER\\OneDrive\\Desktop\\super market 7\\src\\main\\resources\\com\\example\\demo\\supermarket_items.csv";
    @FXML
    public void handleSearch() {
        String code = itemCodeField.getText().trim();
        File file = new File(FILE_PATH);

        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                String[] fields = scanner.nextLine().split(",", -1);
                if (fields.length >= 9 && fields[0].equals(code)) {
                    itemNameField.setText(fields[1]);
                    itemBrandField.setText(fields[2]);
                    priceField.setText(fields[3]);
                    quantityField.setText(fields[4]);
                    categoryCombo.setValue(fields[5]);
                    datePicker.setValue(LocalDate.parse(fields[6]));
                    selectedImage = new File(fields[7]);
                    return;
                }
            }
            AlertUtil.showAlert("Not Found", "Item not found.");
        } catch (IOException e) {
            AlertUtil.showAlert("Error", "Error reading file.");
        }
    }

    @FXML
    public void handleUpdate() {
        String code = itemCodeField.getText().trim();
        String name = itemNameField.getText().trim();
        String brand = itemBrandField.getText().trim();
        String priceStr = priceField.getText().trim();
        String quantityStr = quantityField.getText().trim();
        String category = categoryCombo.getValue();
        LocalDate date = datePicker.getValue();

        // Validate inputs
        if (code.isEmpty() || name.isEmpty() || brand.isEmpty() || priceStr.isEmpty() || quantityStr.isEmpty()
                || category == null || date == null) {
            AlertUtil.showAlert("Validation Error", "Please fill all required fields.");
            return;
        }

        // Validate numeric types
        double price;
        int quantity;
        try {
            price = Double.parseDouble(priceStr);
        } catch (NumberFormatException e) {
            AlertUtil.showAlert("Validation Error", "Price must be a valid number.");
            return;
        }

        try {
            quantity = Integer.parseInt(quantityStr);
        } catch (NumberFormatException e) {
            AlertUtil.showAlert("Validation Error", "Quantity must be an integer.");
            return;
        }

        File inputFile = new File(FILE_PATH);
        File tempFile = new File("temp_items.csv");
        boolean updated = false;

        try (Scanner scanner = new Scanner(inputFile);
             FileWriter writer = new FileWriter(tempFile)) {

            while (scanner.hasNextLine()) {
                String[] fields = scanner.nextLine().split(",", -1);
                if (fields.length >= 9 && fields[0].equals(code)) {
                    String updatedLine = String.join(",",
                            code,
                            name,
                            brand,
                            String.valueOf(price),
                            String.valueOf(quantity),
                            category,
                            date.toString(),
                            (selectedImage != null ? selectedImage.getAbsolutePath() : fields[7]),
                            fields[8] // keep original threshold
                    );
                    writer.write(updatedLine + "\n");
                    updated = true;
                } else {
                    writer.write(String.join(",", fields) + "\n");
                }
            }
        } catch (IOException e) {
            AlertUtil.showAlert("Error", "Failed to update item.");
            return;
        }

        if (inputFile.delete()) {
            tempFile.renameTo(inputFile);
        }

        if (updated) {
            AlertUtil.showAlert("Success", "Item updated successfully.");
            handleClear();
        } else {
            AlertUtil.showAlert("Error", "Item not found");
        }
    }

    @FXML
    public void handleChooseFile() {
        FileChooser chooser = new FileChooser();
        chooser.setTitle("Choose Image");
        chooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Image Files", "*.png", "*.jpg"));
        selectedImage = chooser.showOpenDialog(null);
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
