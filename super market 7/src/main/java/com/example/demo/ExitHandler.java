package com.example.demo;

import javafx.application.Platform;


public class ExitHandler {

    public static void exitApplication() {

        AlertUtil.showAlert("Goodbye", "All changes saved. Exiting...");


        Platform.exit();
        System.exit(0);
    }


}
