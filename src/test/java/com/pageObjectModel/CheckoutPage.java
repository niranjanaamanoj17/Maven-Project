package com.pageObjectModel;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.Base_Class;
import com.interfaceelements.CheckoutPageInterfaceElements;

public class CheckoutPage extends Base_Class implements CheckoutPageInterfaceElements {

    @FindBy(xpath = cart_xpath)
    private WebElement cart;

    @FindBy(xpath = placeorder_xpath)
    private WebElement placeorder;

    @FindBy(id = Name_id)
    private WebElement name;

    @FindBy(id = Country_id)
    private WebElement country; 

    @FindBy(id = City_id)
    private WebElement city;

    @FindBy(id = Creditcard_id)
    private WebElement card;

    @FindBy(id = Month_id)
    private WebElement month;

    @FindBy(id = Year_id)
    private WebElement year;

    @FindBy(xpath = purchase_xpath)
    private WebElement purchase;

    @FindBy(xpath = orderdetails_xpath)
    private WebElement orderdetails;

    @FindBy(xpath = ok_xpath)
    private WebElement ok;

    public CheckoutPage() {
        PageFactory.initElements(driver, this);
    }

    public void CheckoutProduct() throws InterruptedException {
     
        clickOnElement(cart);
        Thread.sleep(2000);

        clickOnElement(placeorder);
        Thread.sleep(2000);

        passInput(name, "Niranjana Manoj");
        passInput(country, "India");
        passInput(city, "Chennai");
        passInput(card, "1828384849494");
        passInput(month, "August");
        passInput(year, "2025");

        clickOnElement(purchase);

            Thread.sleep(2000);
            String details = orderdetails.getText();
            System.out.println("--- Your Order Details ---");
            System.out.println(details);
            takeScreenshot(details);
            clickOnElement(ok);
        
        }
    }
