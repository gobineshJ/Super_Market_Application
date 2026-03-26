package com.example.demo;

public class Dealer {
    // Fields to store dealer details
    public String dealerName;
    public String location;
    public String contactNumber;
    public String item1;
    public String item2;
    public String item3;

    // Constructor
    public Dealer(String dealerName, String location, String contactNumber, String item1, String item2, String item3) {
        this.dealerName = dealerName;
        this.location = location;
        this.contactNumber = contactNumber;
        this.item1 = item1;
        this.item2 = item2;
        this.item3 = item3;
    }

    // Getters
    public String getDealerName() { return dealerName;}
    public String getLocation() { return location; }
    public String getContactNumber(){return contactNumber;}
    public String getItem1() {return item1;}
    public String getItem2() {return item2;}
    public String getItem3() {return item3;}

}
