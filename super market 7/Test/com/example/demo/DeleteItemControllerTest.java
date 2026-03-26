package com.example.demo;

import javafx.application.Platform;
import javafx.scene.control.TextField;
import org.junit.jupiter.api.*;

import java.io.FileWriter;
import java.lang.reflect.Field;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.*;

class DeleteItemControllerTest {

    private DeleteItemController controller;
    private Path tempCsvFile;

    @BeforeAll
    static void initFX() {
        Platform.startup(() -> {});
    }

    @BeforeEach
    void setUp() throws Exception {
        controller = new DeleteItemController();

        // Create temp CSV file with sample items
        tempCsvFile = Files.createTempFile("test_items", ".csv");
        try (FileWriter writer = new FileWriter(tempCsvFile.toFile())) {
            writer.write("ITEM123,Pen,Atlas,100.0,10,Stationery,2025-07-22,img.jpg\n");
            writer.write("ITEM456,Pencil,Deli,50.0,20,Stationery,2025-07-20,img2.jpg\n");
        }

        //  OVERRIDE the FILE_PATH in DeleteItemController to use the temp file
        Field filePathField = DeleteItemController.class.getDeclaredField("FILE_PATH");
        filePathField.setAccessible(true);
        filePathField.set(null, tempCsvFile.toString());

        // Inject deleteItemCodeField
        CountDownLatch latch = new CountDownLatch(1);
        Platform.runLater(() -> {
            controller.deleteItemCodeField = new TextField("ITEM123");
            latch.countDown();
        });
        latch.await(3, TimeUnit.SECONDS);
    }

    @Test
    void handleDeleteItem() throws Exception {
        // Run the delete logic on JavaFX thread
        CountDownLatch latch = new CountDownLatch(1);
        Platform.runLater(() -> {
            controller.handleDeleteItem();
            latch.countDown();
        });
        latch.await(3, TimeUnit.SECONDS);

        String content = Files.readString(tempCsvFile);

        assertFalse(content.contains("ITEM123"));
        assertTrue(content.contains("ITEM456"));
    }
}
