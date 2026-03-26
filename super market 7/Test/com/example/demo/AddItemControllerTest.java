package com.example.demo;

import javafx.application.Platform;
import javafx.scene.control.*;
import org.junit.jupiter.api.*;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.*;

class AddItemControllerTest {

    private AddItemController controller;
    private Path tempFile;
    private File fakeImage;

    @BeforeAll
    static void initFX() {
        Platform.startup(() -> {});
    }

    @BeforeEach
    void setUp() throws Exception {
        controller = new AddItemController();

        fakeImage = File.createTempFile("test_img", ".jpg");
        fakeImage.deleteOnExit();

        tempFile = Files.createTempFile("items", ".csv");
        tempFile.toFile().deleteOnExit();

        CountDownLatch latch = new CountDownLatch(1);
        Platform.runLater(() -> {
            controller.itemCodeField = new TextField("ITEM123");
            controller.itemNameField = new TextField("Pen");
            controller.itemBrandField = new TextField("Atlas");
            controller.priceField = new TextField("100.0");
            controller.quantityField = new TextField("10");

            controller.categoryCombo = new ComboBox<>();
            controller.categoryCombo.getItems().add("Stationery");
            controller.categoryCombo.setValue("Stationery");

            controller.datePicker = new DatePicker(LocalDate.of(2025, 7, 22));
            controller.selectedImage = fakeImage;
            latch.countDown();
        });
        latch.await(3, TimeUnit.SECONDS);

        Field pathField = AddItemController.class.getDeclaredField("FILE_PATH");
        pathField.setAccessible(true);
        pathField.set(null, tempFile.toString());
    }

    @Test
    void handleSave() {
        CountDownLatch latch = new CountDownLatch(1);
        Platform.runLater(() -> {
            controller.handleSave();
            latch.countDown();
        });
        try {
            latch.await(3, TimeUnit.SECONDS);
            String content = Files.readString(tempFile);
            assertTrue(content.contains("ITEM123,Pen,Atlas,100.0,10,Stationery,2025-07-22"));
        } catch (Exception e) {
            fail("Exception occurred: " + e.getMessage());
        }
    }

    @Test
    void handleClear() {
        CountDownLatch latch = new CountDownLatch(1);
        Platform.runLater(() -> {
            controller.handleClear();

            assertEquals("", controller.itemCodeField.getText());
            assertEquals("", controller.itemNameField.getText());
            assertEquals("", controller.itemBrandField.getText());
            assertEquals("", controller.priceField.getText());
            assertEquals("", controller.quantityField.getText());
            assertNull(controller.categoryCombo.getValue());
            assertNull(controller.datePicker.getValue());
            assertNull(controller.selectedImage);

            latch.countDown();
        });

        try {
            latch.await(3, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            fail("Interrupted during clear test: " + e.getMessage());
        }
    }

    @Test
    void handleChooseFile() {
        CountDownLatch latch = new CountDownLatch(1);
        Platform.runLater(() -> {
            controller.selectedImage = fakeImage;

            assertNotNull(controller.selectedImage);
            assertTrue(controller.selectedImage.getName().endsWith(".jpg"));

            latch.countDown();
        });

        try {
            latch.await(3, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            fail("Interrupted during file choose test: " + e.getMessage());
        }
    }
}
