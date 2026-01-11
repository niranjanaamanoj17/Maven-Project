package com.pageObjectManager;

import com.pageObjectModel.CheckoutPage;
import com.pageObjectModel.LoginPage;
import com.pageObjectModel.SearchPage;
import com.utility.FileReaderManager;


public class PageObjectManager {

	private LoginPage loginPage;
    private FileReaderManager fileReader;
    private SearchPage searchPage;
    private CheckoutPage checkoutPage;
    private static PageObjectManager pageObjectManager;

   
    private PageObjectManager() {}

    public static PageObjectManager getPageObjectManager() {
        if (pageObjectManager == null) {
            pageObjectManager = new PageObjectManager();
        }
        return pageObjectManager;
    }

    public LoginPage getLoginPage() {
        if (loginPage == null) {
            loginPage = new LoginPage();
        }
        return loginPage;
    }

    public FileReaderManager getFileReader() {
        if (fileReader == null) {
            fileReader = new FileReaderManager();
        }
        return fileReader;
    }

    public SearchPage getSearchPage() {
        if (searchPage == null) {
            searchPage = new SearchPage();
        }
        return searchPage;
    }

    public CheckoutPage getCheckoutPage() {
        if (checkoutPage == null) {
            checkoutPage = new CheckoutPage();
        }
        return checkoutPage;
    }
}