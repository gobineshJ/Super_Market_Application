package com.example.demo;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.event.ActionEvent;
import java.io.*;
import java.util.*;

public class HomeController {
    // TableView and TableColumns to display item details in the GUI
    @FXML
    public TableView<Item> tableView;
    @FXML private TableColumn<Item, String> itemCodeColumn;
    @FXML private TableColumn<Item, String> nameColumn;
    @FXML private TableColumn<Item, String> brandColumn;
    @FXML private TableColumn<Item, Double> priceColumn;
    @FXML private TableColumn<Item, Integer> quantityColumn;
    @FXML private TableColumn<Item, String> categoryColumn;
    @FXML private TableColumn<Item, String> purchasedDateColumn;
    @FXML private TableColumn<Item, Integer> thresholdColumn;

    @FXML
    public TextField itemCodeField;
    @FXML
    public TextField thresholdField;

    private  String FILE_PATH = "C:\\Users\\USER\\OneDrive\\Desktop\\super market 7\\src\\main\\resources\\com\\example\\demo\\supermarket_items.csv";

    // Mapping TableColumn fields to corresponding Item properties
    @FXML
    public void initialize() {
        itemCodeColumn.setCellValueFactory(new PropertyValueFactory<>("itemCode"));
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        brandColumn.setCellValueFactory(new PropertyValueFactory<>("brand"));
        priceColumn.setCellValueFactory(new PropertyValueFactory<>("price"));
        quantityColumn.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        categoryColumn.setCellValueFactory(new PropertyValueFactory<>("category"));
        purchasedDateColumn.setCellValueFactory(new PropertyValueFactory<>("purchasedDate"));
        thresholdColumn.setCellValueFactory(new PropertyValueFactory<>("threshold"));

        loadItemsFromFile();
    }
    // Loads item data from the CSV file and populates the TableView
    public void loadItemsFromFile() {
        tableView.getItems().clear(); // Clear existing data
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 9) {
                    int quantity = Integer.parseInt(parts[4]);
                    int threshold = Integer.parseInt(parts[8]);
                    if (quantity < threshold) {
                        Item item = new Item(
                                parts[0], // Item Code
                                parts[1], // Name
                                parts[2], // Brand
                                Double.parseDouble(parts[3]), // Price
                                quantity,
                                parts[5], // Category
                                parts[6], // Purchased Date
                                parts[7], // Image Path
                                threshold
                        );
                        tableView.getItems().add(item);
                    }
                }
            }
        } catch (IOException | NumberFormatException e) {
            e.printStackTrace();
        }
    }


    @FXML
    public void handleSaveThreshold(ActionEvent event) {
        String itemCode = itemCodeField.getText().trim();
        String thresholdStr = thresholdField.getText().trim();

        if (itemCode.isEmpty() || thresholdStr.isEmpty()) {
            AlertUtil.showAlert(Alert.AlertType.WARNING, "Validation Error", "Please enter both item code and threshold.");
            return;
        }

        try {
            int newThreshold = Integer.parseInt(thresholdStr);

            List<String[]> updatedLines = new ArrayList<>();
            boolean itemFound = false;

            // Read file and update the matching item's threshold
            try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    String[] parts = line.split(",");
                    if (parts.length >= 9 && parts[0].equals(itemCode)) {
                        parts[8] = String.valueOf(newThreshold);
                        itemFound = true;
                    }
                    updatedLines.add(parts);
                }
            }

            if (!itemFound) {
                AlertUtil.showAlert(Alert.AlertType.ERROR, "Not Found", "Item code not found in the file.");
                return;
            }

            // Write all lines (including updated one) back to the file
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH))) {
                for (String[] lineParts : updatedLines) {
                    writer.write(String.join(",", lineParts));
                    writer.newLine();
                }
            }

            AlertUtil.showAlert(Alert.AlertType.INFORMATION, "Success", "Threshold updated successfully.");
            loadItemsFromFile();
            itemCodeField.clear();
            thresholdField.clear();

        } catch (NumberFormatException e) {
            AlertUtil.showAlert(Alert.AlertType.ERROR, "Invalid Input", "Please enter a valid number for threshold.");
        } catch (IOException e) {
            e.printStackTrace();
            AlertUtil.showAlert(Alert.AlertType.ERROR, "File Error", "Failed to update file.");
        }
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
