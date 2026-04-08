package main.najah.test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.api.DisplayName;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import main.najah.code.Product;

@DisplayName("Product Tests")
public class ProductTest {
    Product p;

	@BeforeEach
	@DisplayName("Setup before each test")
	void setUp() throws Exception {
	}

	@ParameterizedTest
	@CsvSource({
		"Laptop, 1000",
		"Phone, 500",
	})
	@DisplayName("Test product creation with valid inputs")
	void testProduct(String name, double price) {
		Product p = new Product(name,price);
		assertEquals(name, p.getName());
		assertEquals(price,p.getPrice());
		assertEquals(0, p.getDiscount());
		assertThrows(IllegalArgumentException.class, () -> new Product("Invalid", -100), "Expected negative price to throw");
	}

	@Test
	@DisplayName("Test applying discounts to the product")
	void testApplyDiscount() {
		assertThrows(IllegalArgumentException.class, () -> new Product("Invalid", 100).applyDiscount(-10), "Expected discount < 0 to throw");
		assertThrows(IllegalArgumentException.class, () -> new Product("Invalid", 100).applyDiscount(60), "Expected discount > 50 to throw");
		Product p = new Product("TV", 200);
		p.applyDiscount(10);
		assertEquals(10, p.getDiscount());
	}
	
	@Test
	@DisplayName("Test calculating the final price after discount")
	void testGetFinalPrice() {
		Product p = new Product("TV", 200);
		assertEquals(200,p.getFinalPrice());
	}
}
