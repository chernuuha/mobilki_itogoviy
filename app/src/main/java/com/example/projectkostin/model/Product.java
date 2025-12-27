package com.example.projectkostin.model;

public class Product {
    private int id;
    private String name;
    private String brand;
    private double price;
    private String description;
    private String category;
    private String imageResName; // ← String!

    public Product(int id, String name, String brand, double price, String description, String category, String imageResName) {
        this.id = id;
        this.name = name;
        this.brand = brand;
        this.price = price;
        this.description = description;
        this.category = category;
        this.imageResName = imageResName;
    }

    // Геттеры
    public int getId() { return id; }
    public String getName() { return name; }
    public String getBrand() { return brand; }
    public double getPrice() { return price; }
    public String getDescription() { return description; }
    public String getCategory() { return category; }
    public String getImageResName() { return imageResName; }
}