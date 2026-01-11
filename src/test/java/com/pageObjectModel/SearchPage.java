package com.pageObjectModel;


import org.openqa.selenium.Alert;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.Base_Class;
import com.interfaceelements.LoginPageInterfaceElements;
import com.interfaceelements.SearchPageInterfaceElements;
import com.pageObjectManager.PageObjectManager;

public class SearchPage extends Base_Class implements SearchPageInterfaceElements {

	
	@FindBy(xpath = search_xpath)
    private WebElement search;

    @FindBy(xpath = laptop_xpath)
    private WebElement laptopselect;

    @FindBy(xpath = Cart_xpath)
    private WebElement Addtocart;
	
    public SearchPage() {
        PageFactory.initElements(driver, this);
    }
	
    public void searchProduct() throws InterruptedException {
     
        clickOnElement(search);
        Thread.sleep(2000); 

        clickOnElement(laptopselect);
        Thread.sleep(2000);

        clickOnElement(Addtocart);
        Thread.sleep(2000);

     
        Alert alert = driver.switchTo().alert();
        System.out.println("Alert Message: " + alert.getText());
        alert.accept();
    }

    }

	
	
	
	

