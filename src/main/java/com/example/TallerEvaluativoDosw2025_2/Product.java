package com.example.TallerEvaluativoDosw2025_2;

public class Product {
    private String name;
    private double price;
    private int stock;
    private Category category;

    public Product(String name, double price, int stock, Category category){
        if(price < 0){
            throw new IllegalArgumentException("Price cannot be negative");
        }
        if(stock < 0){
            throw new IllegalArgumentException("Stock cannot be negative");
        }
        this.name = name.toLowerCase();
        this.price = price;
        this.stock = stock;
        this.category = category;
    }

    public String getName(){
        return name;
    }

    public int getStock(){
        return stock;
    }

    public double getPrice(){
        return price;
    }

    public Category getCategory(){
        return category;
    }

    public void setStock(int stock){
        if(stock < 0){
            throw new IllegalArgumentException("Stock cannot be negative");
        }
        this.stock = stock;
    }

}
