package com.testNGCheck;

import org.testng.annotations.Test;

public class Priority_Class {

	
	@Test (priority = -2)
	private void loginpage() {
		System.out.println("Login Page");
	}
	
	@Test (priority = -1)
	private void Searchpage() {
		System.out.println("Search Page");
	}
	
	@Test (priority = 0)
	private void AddtoCart() {
		System.out.println("Add To Cart");
     }
	
	
	@Test (priority = 1)
	private void Paymentpage() {
		System.out.println("Payment Page");

	}
	
	
	@Test (priority = 2)
	private void Logoutpage() {
		System.out.println("Logout Page");

	}

	}

