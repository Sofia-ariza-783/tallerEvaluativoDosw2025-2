package com.example.TallerEvaluativoDosw2025_2;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class TallerEvaluativoDosw20252ApplicationTests {
	@Nested
	class ProductTest {
		@Test
		public void testProductConstructorShouldCreateProductCorrectlyWhenAllParametersAreValid() {
			Product product = new Product("Product", 1.0, 1, Category.ELECTRONICS);
			assertNotNull(product);
			assertEquals("product", product.getName());
			assertEquals(1.0, product.getPrice());
			assertEquals(1, product.getStock());
			assertEquals(Category.ELECTRONICS, product.getCategory());
		}

		@Test
		public void testProductConstructorShouldThrowExceptionWhenPriceIsNegative() {
			assertThrows(IllegalArgumentException.class, () -> new Product("Product", -1.0, 1, Category.ELECTRONICS));
		}

		@Test
		public void testProductConstructorShouldThrowExceptionWhenStockIsNegative() {
			assertThrows(IllegalArgumentException.class, () -> new Product("Product", 1.0, -1, Category.ELECTRONICS));
		}

	}

	@Nested
	class StockManagerSystemTest {
		@Test
		public void testAddProductShouldAddProductToStock() {
			Product product = new Product("Product", 1.0, 1, Category.ELECTRONICS);
			StockManagerSystem stockManagerSystem = new StockManagerSystem();
			stockManagerSystem.addProduct(product);
			assertEquals(1, stockManagerSystem.getProducts().size());
		}

		@Test
		public void testAddProductShouldUpdateStockIfAddedProductAlreadyExist() {
			Product product = new Product("Product", 1.0, 1, Category.ELECTRONICS);
			StockManagerSystem stockManagerSystem = new StockManagerSystem();
			stockManagerSystem.addProduct(product);
			stockManagerSystem.addProduct(product);
			assertEquals(2, product.getStock());
		}

		@Test
		public void testUpdateProductStockShouldUpdateProductStock() {
			Product product = new Product("product", 1.0, 1, Category.ELECTRONICS);
			StockManagerSystem stockManagerSystem = new StockManagerSystem();
			stockManagerSystem.addProduct(product);
			stockManagerSystem.updateProductStock("product", 1);
			assertEquals(2, product.getStock());
		}
	}

	@Nested
	class ObserverTest {
		private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
		StockManagerSystem stockManagerSystem;

		@BeforeEach
		public void setUp() {
			stockManagerSystem = new StockManagerSystem();
			DependencyInyector.injectDependencies(stockManagerSystem);
			System.setOut(new PrintStream(outContent));
		}

		@Test
		public void testStockAgentShouldPrintStockWhenProductIsAdded() {
			Product product = new Product("Product", 1.0, 5, Category.ELECTRONICS);
			stockManagerSystem.addProduct(product);
			assertTrue(outContent.toString().contains("Producto: product -> 5 unidades disponibles"));
		}

		@Test
		public void testLowStockAgentShouldPrintLowStockWhenProductStockIsLow() {
			Product product = new Product("Product", 1.0, 3, Category.ELECTRONICS);
			stockManagerSystem.addProduct(product);
			assertTrue(outContent.toString().contains("Alerta!!! El producto product tiene un stock bajo, solo quedan 3 unidades"));
		}
	}
}
