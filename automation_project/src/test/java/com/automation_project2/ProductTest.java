package com.automation_project2;

import org.testng.annotations.Test;

public class ProductTest {
	@Test(groups = "smoke")
	public void createProduct() {
		System.out.println("product is created ");
	}
	@Test(groups = "regression")
	public void editProduct() {
		System.out.println("product is edited");
	}

}
