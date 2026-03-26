package com.example.demo;

import javafx.application.Platform;
import javafx.scene.control.*;
import org.junit.jupiter.api.*;

import java.io.File;
import java.io.FileWriter;
import java.lang.reflect.Field;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.*;

class UpdateItemControllerTest {

    private UpdateItemController controller;
    private Path tempCsvFile;

    @BeforeAll
    static void initFX() {
        Platform.startup(() -> {});
    }

    @BeforeEach
    void setUp() throws Exception {
        controller = new UpdateItemController();

        tempCsvFile = Files.createTempFile("test_items", ".csv");
        try (FileWriter writer = new FileWriter(tempCsvFile.toFile())) {
            writer.write("ITEM123,Pen,Atlas,100.0,10,Stationery,2025-07-22,img.jpg,5\n");
            writer.write("ITEM456,Pencil,Deli,50.0,20,Stationery,2025-07-20,img2.jpg,3\n");
        }

        // Override FILE_PATH
        Field filePathField = UpdateItemController.class.getDeclaredField("FILE_PATH");
        filePathField.setAccessible(true);
        filePathField.set(null, tempCsvFile.toString());

        CountDownLatch latch = new CountDownLatch(1);
        Platform.runLater(() -> {
            controller.itemCodeField = new TextField("ITEM123");
            controller.itemNameField = new TextField();
            controller.itemBrandField = new TextField();
            controller.priceField = new TextField();
            controller.quantityField = new TextField();
            controller.categoryCombo = new ComboBox<>();
            controller.datePicker = new DatePicker();
            controller.chooseFileBtn = new Button();
            controller.initialize();
            latch.countDown();
        });
        latch.await(3, TimeUnit.SECONDS);
    }

    @Test
    void handleSearch() throws Exception {
        CountDownLatch latch = new CountDownLatch(1);
        Platform.runLater(() -> {
            controller.handleSearch();
            assertEquals("Pen", controller.itemNameField.getText());
            assertEquals("Atlas", controller.itemBrandField.getText());
            assertEquals("100.0", controller.priceField.getText());
            assertEquals("10", controller.quantityField.getText());
            assertEquals("Stationery", controller.categoryCombo.getValue());
            assertEquals(LocalDate.parse("2025-07-22"), controller.datePicker.getValue());
            latch.countDown();
        });
        latch.await(3, TimeUnit.SECONDS);
    }

    @Test
    void handleUpdate() throws Exception {
        CountDownLatch latch = new CountDownLatch(1);
        Platform.runLater(() -> {
            controller.itemCodeField.setText("ITEM123");
            controller.itemNameField.setText("UpdatedPen");
            controller.itemBrandField.setText("NewBrand");
            controller.priceField.setText("150.0");
            controller.quantityField.setText("5");
            controller.categoryCombo.setValue("Stationery");
            controller.datePicker.setValue(LocalDate.of(2025, 7, 30));

            controller.handleUpdate();
            latch.countDown();
        });
        latch.await(3, TimeUnit.SECONDS);

        String content = Files.readString(tempCsvFile);
        assertTrue(content.contains("UpdatedPen"));
        assertTrue(content.contains("NewBrand"));
        assertTrue(content.contains("150.0"));
    }

    @Test
    void handleChooseFile() throws Exception {
        // Not testing actual file chooser popup (UI), just test assignment
        File dummyImage = Files.createTempFile("test_img", ".jpg").toFile();

        CountDownLatch latch = new CountDownLatch(1);
        Platform.runLater(() -> {
            controller.selectedImage = dummyImage;
            assertNotNull(controller.selectedImage);
            assertTrue(controller.selectedImage.getAbsolutePath().contains(".jpg"));
            latch.countDown();
        });
        latch.await(3, TimeUnit.SECONDS);
    }

    @Test
    void handleClear() throws Exception {
        CountDownLatch latch = new CountDownLatch(1);
        Platform.runLater(() -> {
            controller.itemCodeField.setText("code");
            controller.itemNameField.setText("name");
            controller.itemBrandField.setText("brand");
            controller.priceField.setText("100");
            controller.quantityField.setText("10");
            controller.categoryCombo.setValue("Stationery");
            controller.datePicker.setValue(LocalDate.of(2025, 7, 30));
            controller.selectedImage = new File("dummy.jpg");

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
        latch.await(3, TimeUnit.SECONDS);
    }
}
