package com.example.demo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.Button;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Comparator;

public class SelectDealersController {
    // TableViews for displaying all dealers and the selected dealers
    @FXML private TableView<Dealer> dealersTable;
    @FXML private TableView<Dealer> selectedDealersTable;

    // Columns for main dealer list
    @FXML private TableColumn<Dealer, String> dealerNameColumn;
    @FXML private TableColumn<Dealer, String> locationColumn;
    @FXML private TableColumn<Dealer, String> contactNumberColumn;
    @FXML private TableColumn<Dealer, String> item1Column;
    @FXML private TableColumn<Dealer, String> item2Column;
    @FXML private TableColumn<Dealer, String> item3Column;

    // Columns for selected dealers list
    @FXML private TableColumn<Dealer, String> selDealerNameColumn;
    @FXML private TableColumn<Dealer, String> selLocationColumn;
    @FXML private TableColumn<Dealer, String> selContactNumberColumn;
    @FXML private TableColumn<Dealer, String> selItem1Column;
    @FXML private TableColumn<Dealer, String> selItem2Column;
    @FXML private TableColumn<Dealer, String> selItem3Column;

    @FXML private Button selectDealersButton;

    public final ObservableList<Dealer> dealerList = FXCollections.observableArrayList();
    private final ObservableList<Dealer> sortedDealerList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        // Link each table column to the corresponding Dealer property
        dealerNameColumn.setCellValueFactory(new PropertyValueFactory<>("dealerName"));
        locationColumn.setCellValueFactory(new PropertyValueFactory<>("location"));
        contactNumberColumn.setCellValueFactory(new PropertyValueFactory<>("contactNumber"));
        item1Column.setCellValueFactory(new PropertyValueFactory<>("item1"));
        item2Column.setCellValueFactory(new PropertyValueFactory<>("item2"));
        item3Column.setCellValueFactory(new PropertyValueFactory<>("item3"));

        // Setup selected dealers table columns
        selDealerNameColumn.setCellValueFactory(new PropertyValueFactory<>("dealerName"));
        selLocationColumn.setCellValueFactory(new PropertyValueFactory<>("location"));
        selContactNumberColumn.setCellValueFactory(new PropertyValueFactory<>("contactNumber"));
        selItem1Column.setCellValueFactory(new PropertyValueFactory<>("item1"));
        selItem2Column.setCellValueFactory(new PropertyValueFactory<>("item2"));
        selItem3Column.setCellValueFactory(new PropertyValueFactory<>("item3"));


        loadDealersFromCSV();

        dealersTable.setItems(dealerList);

        selectDealersButton.setOnAction(event -> {
            // Shuffle the dealer list
            List<Dealer> shuffled = new ArrayList<>(dealerList);
            Collections.shuffle(shuffled);

            // Pick 4 random dealers
            List<Dealer> randomFour = shuffled.subList(0, Math.min(4, shuffled.size()));


            bubbleSortByLocation(randomFour);

            // Display in the table
            sortedDealerList.setAll(randomFour);
            selectedDealersTable.setItems(sortedDealerList);
        });
    }
    public static String FILE_PATH = "C:\\Users\\USER\\OneDrive\\Desktop\\super market 7\\src\\main\\resources\\com\\example\\demo\\supermarket_dealers.csv";


    public void loadDealersFromCSV() {
        String filePath = FILE_PATH;
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] fields = line.split(",", -1);
                if (fields.length >= 6) {
                    dealerList.add(new Dealer(
                            fields[0], // dealerName
                            fields[1], // location
                            fields[2], // contactNumber
                            fields[3], // item1
                            fields[4], // item2
                            fields[5]  // item3
                    ));
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /*private*/public void bubbleSortByLocation(List<Dealer> dealers) {
        int n = dealers.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (dealers.get(j).getLocation().compareToIgnoreCase(dealers.get(j + 1).getLocation()) > 0) {
                    // Swap dealers[j] and dealers[j + 1]
                    Dealer temp = dealers.get(j);
                    dealers.set(j, dealers.get(j + 1));
                    dealers.set(j + 1, temp);
                }
            }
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
