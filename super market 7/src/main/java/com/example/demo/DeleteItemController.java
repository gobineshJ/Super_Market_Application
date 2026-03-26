package com.example.demo;


import javafx.event.ActionEvent;
import javafx.fxml.FXML;

import javafx.scene.control.TextField;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class DeleteItemController {

    private static String FILE_PATH = "C:\\Users\\USER\\OneDrive\\Desktop\\super market 7\\src\\main\\resources\\com\\example\\demo\\supermarket_items.csv";

    @FXML
    public TextField deleteItemCodeField;

    @FXML
    public void handleDeleteItem() {
        String code = deleteItemCodeField.getText().trim();
        if (code.isEmpty()) {
            AlertUtil.showAlert("Error", "Please enter an item code.");
            return;
        }

        File original = new File(FILE_PATH);
        File temp = new File("temp_items.csv");
        boolean deleted = false;

        try (Scanner scanner = new Scanner(original); FileWriter writer = new FileWriter(temp)) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                if (!line.startsWith(code + ",")) {
                    writer.write(line + "\n");
                } else {
                    deleted = true;
                }
            }
        } catch (IOException e) {
            AlertUtil.showAlert("Error", "Could not delete item.");
            return;
        }

        if (original.delete()) temp.renameTo(original);

        if (deleted) {
            AlertUtil.showAlert("Success", "Item deleted.");
            deleteItemCodeField.clear();
        } else {
            AlertUtil.showAlert("Not Found", "Item code not found.");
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
