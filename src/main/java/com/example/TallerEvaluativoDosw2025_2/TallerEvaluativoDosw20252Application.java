package com.example.TallerEvaluativoDosw2025_2;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Scanner;

@SpringBootApplication
public class TallerEvaluativoDosw20252Application {
	private static StockManagerSystem stockManagerSystem;
	private static final Scanner scanner = new Scanner(System.in);

	public static void main(String[] args) {
		SpringApplication.run(TallerEvaluativoDosw20252Application.class, args);
		stockManagerSystem = new StockManagerSystem();
		DependencyInyector.injectDependencies(stockManagerSystem);
		mainMenu();
	}

	public static void mainMenu(){
		System.out.println("Sistema de Control de Stock de productos\n________________________");
		System.out.println("1. Agregar producto\n2. Actualizar stock\n3. Salir");
		System.out.print("Ingrese una opcion: ");
		int option = scanner.nextInt();

		switch (option) {
			case 1:
				AddProductMenu();
				break;
			case 2:
				UpdateStockMenu();
				break;
			case 3:
				break;
			default:
				System.out.println("Opcion no valida");
		}
	}

	public static void UpdateStockMenu() {
		System.out.println("Actualizar stock de un producto\n________________________");
		System.out.print("Ingrese cuantos productos desea actualizar:");
		int quantity = scanner.nextInt();
		scanner.nextLine();
		for (int i = 0; i!=quantity; i++){
			System.out.print("Ingrese el nombre del producto: ");
			String productName = scanner.nextLine();
			System.out.print("Ingrese la cantidad a agregar o restar de stock: ");
			int stock = scanner.nextInt();
			stockManagerSystem.updateProductStock(productName, stock);
			scanner.nextLine();
		}
		mainMenu();

	}

	public static void AddProductMenu() {
		System.out.println("Agregar producto\n________________________");
		System.out.print("Ingrese cuantos productos desea agregar:");
		int quantity = scanner.nextInt();
		scanner.nextLine();

		for (int i = 0; i!=quantity; i++) {
			System.out.print("Ingrese el nombre del producto: ");
			String productName = scanner.nextLine();
			System.out.print("Ingrese el precio del producto: ");
			int price = scanner.nextInt();
			System.out.print("Ingrese la cantidad de stock: ");
			int stock = scanner.nextInt();
			System.out.print("Ingrese la categoria del producto: ");
			scanner.nextLine();
			String category = scanner.nextLine();
			Category categoryEnum = Category.valueOf(category.toUpperCase());
			Product product = new Product(productName, price, stock, categoryEnum);

			stockManagerSystem.addProduct(product);
		}
		mainMenu();

	}

}
