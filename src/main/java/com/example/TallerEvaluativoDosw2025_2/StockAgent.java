package com.example.TallerEvaluativoDosw2025_2;

public class StockAgent implements Observer {
    public static final int LOW_STOCK_QUANTITY = 5;

    public void onUpdate(Product product){
        System.out.println("Producto: "+ product.getName()+ " -> "+product.getStock()+" unidades disponibles");
    }
}
