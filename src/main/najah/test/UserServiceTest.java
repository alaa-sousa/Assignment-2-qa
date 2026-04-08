package main.najah.test;

import main.najah.code.UserService;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.api.DisplayName;

import org.junit.jupiter.api.Test;

@DisplayName("UserService Tests")
public class UserServiceTest {
		
	@Test
	@DisplayName("Test valid email addresses")
	void isValidEmailTest() {
		UserService u = new UserService();
		
		assertFalse(u.isValidEmail(null));
		
		assertTrue(u.isValidEmail("@."));
		assertTrue(u.isValidEmail("test@example.com"));
		
		assertFalse(u.isValidEmail("testexample.com"));
		assertFalse(u.isValidEmail("test@examplecom"));
	}
	
	@ParameterizedTest
	@CsvSource({
		"admin, 1234, true",
		"admin, wrong, false",
		"user, 1234, false",
	})
	@DisplayName("Test user authentication with various credentials")
	void authenticationTest(String username, String password, boolean expected) {
		UserService u = new UserService();
		assertEquals(expected, u.authenticate(username, password));
	}
	
}
