package com.testNGCheck;

import org.testng.annotations.Test;

public class Group_of_Grouping {

	
	 
	@Test (groups = "VEG")
	private void Idly() {
		System.out.println("Idly");
	}
	
	
	@Test(groups = "VEG")
	private void Poori() {
		System.out.println("Poori");
	}
	
	
	@Test(groups = "VEG")
	private void Dosa() {
		System.out.println("Dosa");
	}
	
	
	@Test(groups = "NON - VEG")
	private void Chicken() {
		System.out.println("Chicken");
	}
	
	
	@Test(groups = "NON - VEG")
	private void Fish() {
		System.out.println("Fish");
	}
	
	
	@Test(groups = "EC")
	private void Lapto() {
		System.out.println("Laptop");
	}
	
	
	@Test(groups = "EC")
	private void Mobile() {
		System.out.println("Mobile");
	}
	
	
	@Test(groups = "EC")
	private void Watch() {
		System.out.println("Watch");
	}
	
	
	
	
	
	
	
	
	
}
