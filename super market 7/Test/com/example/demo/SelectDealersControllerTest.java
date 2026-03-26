package com.example.demo;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.FileWriter;
import java.lang.reflect.Field;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SelectDealersControllerTest {

    private SelectDealersController controller;
    private Path tempCsvFile;

    @BeforeEach
    void setUp() throws Exception {
        controller = new SelectDealersController();

        // Create temp dealer file
        tempCsvFile = Files.createTempFile("test_dealers", ".csv");
        try (FileWriter writer = new FileWriter(tempCsvFile.toFile())) {
            writer.write("DealerA,Colombo,0771234567,ItemA,ItemB,ItemC\n");
            writer.write("DealerB,Jaffna,0772345678,ItemX,ItemY,ItemZ\n");
        }

        // Override static FILE_PATH
        Field filePathField = SelectDealersController.class.getDeclaredField("FILE_PATH");
        filePathField.setAccessible(true);
        filePathField.set(null, tempCsvFile.toString());
    }

    @Test
    void loadDealersFromCSV() {
        controller.loadDealersFromCSV();
        assertFalse(controller.dealerList.isEmpty());
        assertEquals("DealerA", controller.dealerList.get(0).getDealerName());
        assertEquals("Jaffna", controller.dealerList.get(1).getLocation());
    }

    @Test
    void bubbleSortByLocation() {
        List<Dealer> dealers = new ArrayList<>();
        dealers.add(new Dealer("A", "Colombo", "077", "", "", ""));
        dealers.add(new Dealer("B", "Jaffna", "078", "", "", ""));
        dealers.add(new Dealer("C", "Anuradhapura", "079", "", "", ""));

        controller.bubbleSortByLocation(dealers);

        assertEquals("Anuradhapura", dealers.get(0).getLocation());
        assertEquals("Colombo", dealers.get(1).getLocation());
        assertEquals("Jaffna", dealers.get(2).getLocation());
    }
}
