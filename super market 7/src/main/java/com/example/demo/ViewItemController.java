package com.example.demo;

import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.ImageView;


import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class ViewItemController {

    // FXML UI elements for displaying items
    @FXML
    public TableView<Item> tableView;
    @FXML private TableColumn<Item, String> itemCodeColumn;
    @FXML private TableColumn<Item, String> nameColumn;
    @FXML private TableColumn<Item, String> brandColumn;
    @FXML private TableColumn<Item, String> priceColumn;
    @FXML private TableColumn<Item, String> quantityColumn;
    @FXML private TableColumn<Item, String> categoryColumn;
    @FXML private TableColumn<Item, String> purchasedDateColumn;
    @FXML private TableColumn<Item, ImageView> imagePathColumn;

    @FXML
    public TextField totalItemCountField;
    @FXML
    public TextField totalAmountField;

    // This method is automatically called when the FXML scene loads
    @FXML
    public void initialize() {
        itemCodeColumn.setCellValueFactory(new PropertyValueFactory<>("itemCode"));
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        brandColumn.setCellValueFactory(new PropertyValueFactory<>("brand"));
        priceColumn.setCellValueFactory(new PropertyValueFactory<>("price"));
        quantityColumn.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        categoryColumn.setCellValueFactory(new PropertyValueFactory<>("category"));
        purchasedDateColumn.setCellValueFactory(new PropertyValueFactory<>("purchasedDate"));
        imagePathColumn.setCellValueFactory(data -> new SimpleObjectProperty<>(data.getValue().getImageView()));

        loadItemsFromCSV();
    }

    private static  String FILE_PATH = "C:\\Users\\USER\\OneDrive\\Desktop\\super market 7\\src\\main\\resources\\com\\example\\demo\\supermarket_items.csv";

    // Loads item data from the CSV and displays it in the TableView
    public void loadItemsFromCSV() {
        ObservableList<Item> items = FXCollections.observableArrayList();
        int totalCount = 0;
        double totalAmount = 0.0;

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] fields = line.split(",", -1);
                if (fields.length >= 9) {
                    try {
                        // Create Item object using all 9 CSV fields
                        Item item = new Item(
                                fields[0],               // itemCode
                                fields[1],               // name
                                fields[2],               // brand
                                Double.parseDouble(fields[3]),  // price
                                Integer.parseInt(fields[4]),    // quantity
                                fields[5],               // category
                                fields[6],               // purchasedDate
                                fields[7],               // imagePath
                                Integer.parseInt(fields[8])     // threshold
                        );
                        items.add(item);

                        totalCount += item.getQuantityAsInt();
                        totalAmount += item.getQuantityAsInt() * item.getPriceAsDouble();

                    } catch (NumberFormatException e) {
                        System.out.println("Invalid number format in line: " + line);
                    }
                }
            }

            bubbleSort(items);
            tableView.setItems(items);
            totalItemCountField.setText(String.valueOf(totalCount));
            totalAmountField.setText(String.format("%.2f", totalAmount));

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void bubbleSort(ObservableList<Item> items) {
        int n = items.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                Item current = items.get(j);
                Item next = items.get(j + 1);

                int categoryCompare = current.getCategory().compareToIgnoreCase(next.getCategory());
                int codeCompare = current.getItemCode().compareToIgnoreCase(next.getItemCode());

                if (categoryCompare > 0 || (categoryCompare == 0 && codeCompare > 0)) {
                    items.set(j, next);
                    items.set(j + 1, current);
                }
            }
        }
    }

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
