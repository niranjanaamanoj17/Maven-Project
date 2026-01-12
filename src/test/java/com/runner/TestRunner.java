package com.runner;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.base.Base_Class;

public class TestRunner extends Base_Class {
	public static void main(String[] args) {
		
	
 // Launch Browser		
launchBrowser("Chrome"); 
		
 // Lunch URL
launchUrl("https://letcode.in/dropdowns");
	
// click
WebElement element = driver.findElement(By.id("fruits"));
 element.click();
               
// select dropdown
 dropDown(element,"index","5");
		
// Navigate to 
navigateTo("https://www.myntra.com/");
navigateTo("https://www.amazon.in/");
navigateTo("back");
		
// Naviate to 
driver.navigate().to("https://letcode.in/alert");

// Alert
WebElement simple = driver.findElement(By.id("accept"));
simple.click();
handleAlert("accept", "");

WebElement confirm = driver.findElement(By.id("confirm"));
confirm.click();
handleAlert("dismiss", "");
  
WebElement Prompt = driver.findElement(By.id("prompt"));
handleAlert("sendKeys", "Hello Sir"); // sendKeys anupuna text type aagum
handleAlert("accept", "");

// Action
driver.navigate().to("https://letcode.in/test");
WebElement btnclick = driver.findElement(By.xpath("(//a[@class=\"card-footer-item\"])[3]"));
actionMethods(btnclick,"click");

// Check Box
driver.navigate().to("https://www.amazon.in/deals?ref_=nav_cs_gb");
WebElement oneplus = driver.findElement(By.xpath("//span[text()='OnePlus']"));
checkBox(oneplus);

// Radio Button
driver.navigate().to("https://letcode.in/radio");
WebElement yes = driver.findElement(By.xpath("//input[@id=\"yes\"]"));
radioButton(yes);

	}
}


