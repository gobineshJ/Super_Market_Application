package com.example.demo;

import javafx.application.Platform;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import org.junit.jupiter.api.*;
import java.io.*;
import java.lang.reflect.Field;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.*;

class HomeControllerTest {
    private HomeController controller;
    private Path tempCsvFile;

    @BeforeAll
    static void initFX() {
        Platform.startup(() -> {});
    }

    @BeforeEach
    void setUp() throws Exception {
        controller = new HomeController();

        // Create temporary CSV file with dummy items
        tempCsvFile = Files.createTempFile("test_home_items", ".csv");
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(tempCsvFile.toFile()))) {
            writer.write("ITEM001,Pen,Atlas,50.0,100,Stationery,2025-07-20,img.jpg,5\n");  // Not low stock
            writer.write("ITEM002,Notebook,Malli,200.0,50,Stationery,2025-07-21,img2.jpg,10\n");  // Not low stock
        }
        // Override FILE_PATH
        Field filePathField = HomeController.class.getDeclaredField("FILE_PATH");
        filePathField.setAccessible(true);
        filePathField.set(controller, tempCsvFile.toString());

        // Run JavaFX setup
        CountDownLatch latch = new CountDownLatch(1);
        Platform.runLater(() -> {
            controller.itemCodeField = new TextField("ITEM001");
            controller.thresholdField = new TextField("15");
            controller.tableView = new TableView<>();
            latch.countDown();
        });
        latch.await(3, TimeUnit.SECONDS);
    }

    @Test
    void loadItemsFromFile() throws Exception {
        CountDownLatch latch = new CountDownLatch(1);
        Platform.runLater(() -> {
            controller.loadItemsFromFile();
            assertEquals(0, controller.tableView.getItems().size()); //  No items because none are low stock
            latch.countDown();
        });
        latch.await(3, TimeUnit.SECONDS);
    }

    @Test
    void handleSaveThreshold() throws Exception {
        CountDownLatch latch = new CountDownLatch(1);
        Platform.runLater(() -> {
            controller.handleSaveThreshold(null);  // Simulate button click
            latch.countDown();
        });
        latch.await(3, TimeUnit.SECONDS);

        // Validate that threshold is updated in CSV
        String content = Files.readString(tempCsvFile);
        assertTrue(content.contains("ITEM001,Pen,Atlas,50.0,100,Stationery,2025-07-20,img.jpg,15"));
    }
}
