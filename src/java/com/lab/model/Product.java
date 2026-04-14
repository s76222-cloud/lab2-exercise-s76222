package com.lab.model;

public class Product {
    
    // Attributes ikut table products yang disuruh dalam exercise
    private int id;
    private String name;
    private String category;
    private double price;
    private int quantity;

    // 1. Constructor Kosong (Wajib ada untuk JavaBean)
    public Product() {
    }

    // 2. Constructor dengan ID (Kita guna masa nak Update & Delete data)
    public Product(int id, String name, String category, double price, int quantity) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;
        this.quantity = quantity;
    }

    // 3. Constructor tanpa ID (Kita guna masa nak Insert data baru sebab ID auto-increment)
    public Product(String name, String category, double price, int quantity) {
        this.name = name;
        this.category = category;
        this.price = price;
        this.quantity = quantity;
    }

    // --- Bawah ni semua Getter dan Setter ---

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}