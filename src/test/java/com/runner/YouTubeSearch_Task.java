package com.runner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.utility.ReadExcelData_Task;

public class YouTubeSearch_Task {
	public static void main(String [] args) throws InterruptedException{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.youtube.com/");
		String search = ReadExcelData_Task.getParticularCellData(5, 0);
		
		driver.findElement(By.xpath("//input[@name= 'search_query']")).sendKeys("Java");
		driver.findElement(By.xpath("//span[@class= 'yt-icon-shape ytSpecIconShapeHost']")).submit();
		
	}
}