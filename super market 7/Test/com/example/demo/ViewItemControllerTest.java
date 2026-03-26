package com.example.demo;

import javafx.application.Platform;
import javafx.collections.ObservableList;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import org.junit.jupiter.api.*;

import java.io.FileWriter;
import java.lang.reflect.Field;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.*;

class ViewItemControllerTest {

    private ViewItemController controller;
    private Path tempCsvFile;

    @BeforeAll
    static void initToolkit() throws InterruptedException {
        // Initialize JavaFX Toolkit once before all tests
        CountDownLatch latch = new CountDownLatch(1);
        Platform.startup(() -> {
            latch.countDown();
        });
        if (!latch.await(5, TimeUnit.SECONDS)) {
            throw new RuntimeException("JavaFX platform failed to start");
        }
    }

    @BeforeEach
    void setUp() throws Exception {
        controller = new ViewItemController();

        // Create temporary CSV file with sample data
        tempCsvFile = Files.createTempFile("test_items", ".csv");
        try (FileWriter writer = new FileWriter(tempCsvFile.toFile())) {
            writer.write("ITEM123,Pen,Atlas,100.0,10,Stationery,2025-07-22,img.jpg,5\n");
            writer.write("ITEM456,Pencil,Deli,50.0,20,Stationery,2025-07-20,img2.jpg,3\n");
            writer.write("ITEM789,Eraser,Faber,30.0,15,Office,2025-07-21,img3.jpg,2\n");
        }

        // Override static FILE_PATH field
        Field filePathField = ViewItemController.class.getDeclaredField("FILE_PATH");
        filePathField.setAccessible(true);
        filePathField.set(null, tempCsvFile.toString());

        // Instantiate JavaFX controls on JavaFX thread
        CountDownLatch latch = new CountDownLatch(1);
        Platform.runLater(() -> {
            controller.tableView = new TableView<>();
            controller.totalItemCountField = new TextField();
            controller.totalAmountField = new TextField();
            latch.countDown();
        });
        if (!latch.await(3, TimeUnit.SECONDS)) {
            throw new RuntimeException("Timeout waiting for FX thread");
        }
    }

    @Test
    void loadItemsFromCSV() throws InterruptedException {
        CountDownLatch latch = new CountDownLatch(1);
        Platform.runLater(() -> {
            controller.loadItemsFromCSV();

            ObservableList<Item> items = controller.tableView.getItems();

            assertFalse(items.isEmpty());
            assertEquals(3, items.size());

            Item firstItem = items.get(0);
            assertEquals("ITEM789", firstItem.getItemCode());
            assertEquals("Office", firstItem.getCategory());

            assertEquals("45", controller.totalItemCountField.getText());
            assertEquals("2450.00", controller.totalAmountField.getText());

            latch.countDown();
        });

        if (!latch.await(3, TimeUnit.SECONDS)) {
            fail("Timeout waiting for FX thread");
        }
    }

    @Test
    void bubbleSort() throws InterruptedException {
        CountDownLatch latch = new CountDownLatch(1);

        Platform.runLater(() -> {
            javafx.collections.ObservableList<Item> items = javafx.collections.FXCollections.observableArrayList(
                    new Item("ITEM456", "Pencil", "Deli", 50.0, 20, "Stationery", "2025-07-20", "img2.jpg", 3),
                    new Item("ITEM123", "Pen", "Atlas", 100.0, 10, "Stationery", "2025-07-22", "img.jpg", 5),
                    new Item("ITEM789", "Eraser", "Faber", 30.0, 15, "Office", "2025-07-21", "img3.jpg", 2)
            );

            controller.bubbleSort(items);

            assertEquals("ITEM789", items.get(0).getItemCode());
            assertEquals("ITEM123", items.get(1).getItemCode());
            assertEquals("ITEM456", items.get(2).getItemCode());

            latch.countDown();
        });

        if (!latch.await(3, TimeUnit.SECONDS)) {
            fail("Timeout waiting for FX thread");
        }
    }
}
