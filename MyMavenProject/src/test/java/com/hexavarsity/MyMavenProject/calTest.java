package com.hexavarsity.MyMavenProject;

import junit.framework.Assert;

public class calTest {
	public void testAddition() {
		Calculator c = new Calculator();
		int result = c.add(2, 3);
		Assert.assertEquals(5,result);
	}

}

