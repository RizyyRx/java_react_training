package unitTest;

import org.junit.*;
import org.junit.Test;

import test.Calculator;

public class CalculatorTest {

	@Test
	public void testAddition() {
		Calculator c = new Calculator();
		int result = c.add(2, 3);
		Assert.assertEquals(5,result);
	}

}
