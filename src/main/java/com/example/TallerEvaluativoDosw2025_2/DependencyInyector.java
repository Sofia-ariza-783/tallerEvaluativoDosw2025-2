package com.example.TallerEvaluativoDosw2025_2;

public class DependencyInyector {
    public static void injectDependencies(StockManagerSystem stockManagerSystem){
        stockManagerSystem.addObserver(new StockAgent());
        stockManagerSystem.addObserver(new LowStockAgent());
    }
}
