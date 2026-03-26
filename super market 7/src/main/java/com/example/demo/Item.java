package com.example.demo;

import javafx.beans.property.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class Item {
    private final SimpleStringProperty itemCode;
    private final SimpleStringProperty name;
    private final SimpleStringProperty brand;
    private final SimpleDoubleProperty price;
    private final SimpleIntegerProperty quantity;
    private final SimpleStringProperty category;
    private final SimpleStringProperty purchasedDate;
    private final StringProperty imagePath;
    private final SimpleIntegerProperty threshold;
    private final StringProperty lowStockThreshold = new SimpleStringProperty("100");

    // Constructor WITH imagePath (used in ViewItemController etc.)
    public Item(String itemCode, String name, String brand, double price, int quantity,
                String category, String purchasedDate, String imagePath, int threshold) {
        this.itemCode = new SimpleStringProperty(itemCode);
        this.name = new SimpleStringProperty(name);
        this.brand = new SimpleStringProperty(brand);
        this.price = new SimpleDoubleProperty(price);
        this.quantity = new SimpleIntegerProperty(quantity);
        this.category = new SimpleStringProperty(category);
        this.purchasedDate = new SimpleStringProperty(purchasedDate);
        this.imagePath = new SimpleStringProperty(imagePath);
        this.threshold = new SimpleIntegerProperty(threshold);
    }

    // Constructor WITHOUT imagePath (used in HomeController)
    public Item(String itemCode, String name, String brand, double price, int quantity,
                String category, String purchasedDate, int threshold) {
        this(itemCode, name, brand, price, quantity, category, purchasedDate, "", threshold);
    }

    // Getters
    public String getItemCode() { return itemCode.get(); }
    public String getName() { return name.get(); }
    public String getBrand() { return brand.get(); }
    public double getPrice() { return price.get(); }
    public int getQuantity() { return quantity.get(); }
    public String getCategory() { return category.get(); }
    public String getPurchasedDate() { return purchasedDate.get(); }
    public String getImagePath() { return imagePath.get(); }
    public int getThreshold() { return threshold.get(); }
    public String getLowStockThreshold() { return lowStockThreshold.get(); }

    // Property Getters (for bindings)
    public StringProperty itemCodeProperty() { return itemCode; }
    public StringProperty nameProperty() { return name; }
    public StringProperty brandProperty() { return brand; }
    public DoubleProperty priceProperty() { return price; }
    public IntegerProperty quantityProperty() { return quantity; }
    public StringProperty categoryProperty() { return category; }
    public StringProperty purchasedDateProperty() { return purchasedDate; }
    public StringProperty imagePathProperty() { return imagePath; }
    public IntegerProperty thresholdProperty() { return threshold; }
    public StringProperty lowStockThresholdProperty() { return lowStockThreshold; }

    // Setters
    public void setThreshold(int value) { threshold.set(value); }
    public void setLowStockThreshold(String value) { lowStockThreshold.set(value); }

    // ImageView generator
    public ImageView getImageView() {
        if (imagePath == null || imagePath.get() == null || imagePath.get().isEmpty()) {
            return new ImageView(); // Empty placeholder
        }
        try {
            Image image = new Image("file:" + imagePath.get(), 100, 100, true, true);
            return new ImageView(image);
        } catch (Exception e) {
            e.printStackTrace();
            return new ImageView();
        }
    }


    public double getPriceAsDouble() {
        return this.price.get();
    }

    public int getQuantityAsInt() {
        return this.quantity.get();
    }
}
