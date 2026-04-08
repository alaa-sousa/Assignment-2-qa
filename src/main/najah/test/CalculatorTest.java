package main.najah.test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Disabled;
import java.time.Duration;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.api.MethodOrderer;

import main.najah.code.Calculator;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@DisplayName("Calculator Tests")
public class CalculatorTest {
	
    Calculator calc;
    
    @BeforeAll
    static void beforeAll() {
        System.out.println("Before All - setup complete");
    }
    
    @AfterAll
    static void afterAll() {
        System.out.println("After All - cleanup done");
    }

	@BeforeEach
	void setUp() throws Exception {
        calc = new Calculator();
        System.out.println("Before Each - new calculator");
	}
	
	  @AfterEach
	    void tearDown() {
	        System.out.println("After Each - test finished");
	  }
	    

	@DisplayName("Test addition of multiple numbers")
	@Test
	@Order(1)
	void testAdd() {
		calc = new Calculator();
		assertEquals(10, calc.add(1, 2, 3, 4));
		assertEquals(0, calc.add());
		assertEquals(-10, calc.add(-1, -2, -3, -4));
	}
	
	@ParameterizedTest
	@CsvSource({
		"10, 2, 5",
		"15, 3, 5",
	})
	@DisplayName("Parameterized test for division")
	@Order(2)
	void testDivide(int a, int b, int expected) {
		Calculator calc = new Calculator();
		assertEquals(expected, calc.divide(a, b));
	}
	
	@Test
	@DisplayName("Test division by zero")
	@Order(3)
	void testDivideByZero() {
		Calculator calc = new Calculator();
		assertThrows(ArithmeticException.class, () -> calc.divide(10, 0), "Expected divide by zero to throw");
	}

	@Test
	@DisplayName("Test factorial calculation")
	@Order(4)
	void testFactorial() {
		Calculator calc = new Calculator();
		assertEquals(120, calc.factorial(5));
		assertEquals(1, calc.factorial(0));
		assertThrows(IllegalArgumentException.class,() -> calc.factorial(-1), "Expected negative input to throw");
	}
	
	@Test
    @DisplayName("Timeout test")
    void testTimeout() {
        assertTimeout(Duration.ofSeconds(1), () -> {
            calc.add(1, 2);
        });
    }
	
	@Test
    @Disabled("This test fails intentionally - fix by correcting expected value")
    void failingTest() {
        assertEquals(100, calc.add(2, 2));
    }
}
