package com.example.TallerEvaluativoDosw2025_2;

import java.util.HashSet;

public class StockManagerSystem {
    private HashSet<Product> products;
    private HashSet<Observer> observers;

    public StockManagerSystem(){
        this.products = new HashSet<>();
        this.observers = new HashSet<>();
    }

    public void addProduct(Product product){
        if(this.products.contains(product)){
            this.updateProductStock(product.getName(), product.getStock());
            return;
        }
        this.products.add(product);
        notifyObservers(product);
    }

    public void updateProductStock(String productName, int stock){
        try{
            Product product = this.products.stream().filter(p -> p.getName().equals(productName)).findFirst().get();
            int currentStock = product.getStock();
            product.setStock(currentStock + stock) ;
            notifyObservers(product);
        }catch(Exception e){
            throw new RuntimeException("Product not found");
        }

    }

    public HashSet<Product> getProducts(){
        return products;
    }

    public void notifyObservers(Product product){
        for(Observer observer : observers){
            observer.onUpdate(product);
        }
    }

    public void addObserver(Observer observer){
        this.observers.add(observer);
    }

}
