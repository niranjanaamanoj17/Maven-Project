package com.testNGCheck;

import org.testng.annotations.Test;

public class Depends_On_Method {

	
	@Test
	private void LoginPage() {
		// int i = 10;
	//	System.out.println(i/0);
		System.out.println("Login Page");
		}
	
	
	
	@Test
	private void SearchPage() {
	System.out.println("Search Page");

	}
	
	
	
	@Test (dependsOnMethods = {"LoginPage" , "SearchPage"})
	private void AddToCard() {
		System.out.println("Add To Cart Page");

	}
	
}
