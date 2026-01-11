package com.pageObjectModel;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.Base_Class;
import com.interfaceelements.LoginPageInterfaceElements;
import com.pageObjectManager.PageObjectManager;


public class LoginPage extends Base_Class implements LoginPageInterfaceElements {
	
	
	@FindBy(xpath = login_xpath)
    private WebElement login;

    @FindBy(id = userName_id)
    private WebElement username;

    @FindBy(css = passWord_css)
    private WebElement password;

    @FindBy(xpath = signin_xpath)
    private WebElement signin;

    @FindBy(id = title_id)
    private WebElement title;

    public LoginPage() {
        PageFactory.initElements(driver, this);
    }

    public void validLogin() throws InterruptedException {
        clickOnElement(login);
        Thread.sleep(2000);
        passInput(username, PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("username"));
        passInput(password, PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("password"));
        clickOnElement(signin);
        Thread.sleep(3000);
        getText(title);
    }
}