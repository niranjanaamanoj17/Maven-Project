package com.testNGCheck;

import org.testng.annotations.Ignore;
import org.testng.annotations.Test;

import com.base.Base_Class;

public class CrossBrowserTesting extends Base_Class {

	@Test
	private void firefoxBrowser() {
		launchBrowser("firefox");
		launchUrl("https://www.firefox.com/");
		System.out.println("BROWSER ID : " + Thread.currentThread().getId());
		browserTermination();
	}
	
	@Test
	private void ChromeBrowser() {
		launchBrowser("Chrome");
		launchUrl("https://www.google.com/");
		System.out.println("BROWSER ID : " + Thread.currentThread().getId());
		browserTermination();
	}
	
	@Ignore
	@Test
	private void edgeBrowser() {
		launchBrowser("edge");
		launchUrl("https://www.edge.com/");
		System.out.println("BROWSER ID : " + Thread.currentThread().getId());
		browserTermination();
	}
	}
	

