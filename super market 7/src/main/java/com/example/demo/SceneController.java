package com.example.demo;

import java.io.*;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import java.util.Scanner;

public class SceneController  {
    @FXML
    private TextField itemCodeField;

    private Stage stage;
    private Scene scene;
    private Parent root;

  public void switchTohome(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("home.fxml"));
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setWidth(1300);
        stage.setHeight(666);
        stage.centerOnScreen();
        stage.setScene(scene);
        stage.show();
    }

    public void switchToadd_item(ActionEvent event) throws IOException{
        Parent root = FXMLLoader.load(getClass().getResource("add_item.fxml"));
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(root, 1300, 666);
        stage.centerOnScreen();
        stage.setScene(scene);
        stage.show();

    }

    public void switchToview_item(ActionEvent event) throws IOException{
        Parent root = FXMLLoader.load(getClass().getResource("view_item.fxml"));
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setWidth(1300);
        stage.setHeight(666);
        stage.centerOnScreen();
        stage.setScene(scene);
        stage.show();

    }

    public void switchTodelete_item(ActionEvent event) throws IOException{
        Parent root = FXMLLoader.load(getClass().getResource("delete_item.fxml"));
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setWidth(1300);
        stage.setHeight(666);
        stage.centerOnScreen();
        stage.setScene(scene);
        stage.show();

    }

    public void switchToupdate_item(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("update_item.fxml"));
        stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setWidth(1300);
        stage.setHeight(666);
        stage.centerOnScreen();
        stage.setScene(scene);
        stage.show();
    }

    public void switchToselect_dealers(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("select_dealers.fxml"));
        stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setWidth(1300);
        stage.setHeight(666);
        stage.centerOnScreen();
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    private void handleExit(ActionEvent event) {
        ExitHandler.exitApplication();
    }

}



