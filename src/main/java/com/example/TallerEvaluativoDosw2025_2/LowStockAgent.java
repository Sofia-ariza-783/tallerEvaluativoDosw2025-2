package com.example.TallerEvaluativoDosw2025_2;

public class LowStockAgent implements Observer {
    public static final int LOW_STOCK_QUANTITY = 5;

    public void onUpdate(Product product){
        if(product.getStock() < LOW_STOCK_QUANTITY){
            System.out.println("Alerta!!! El producto " + product.getName() + " tiene un stock bajo, solo quedan "+product.getStock()+" unidades");
        }
    }
}
