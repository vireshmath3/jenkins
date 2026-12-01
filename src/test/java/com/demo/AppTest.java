package com.demo;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AppTest {

	@Test
	void testAddition() {
		app app = new App();

		assertEquals(10, app.add(5, 5));

}
}

