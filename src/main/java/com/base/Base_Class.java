package com.base;

import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.File;
import java.time.Duration;
import java.util.List;
import java.util.Set;
import org.junit.Assert;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public abstract class Base_Class {

	/*
	
// Browser Launch
	public static WebDriver driver;
	protected static WebDriver launchBrowser (String browserName) {
	try {
		if(browserName.equalsIgnoreCase("Chrome")) {
			driver = new ChromeDriver();
		}else if(browserName.equalsIgnoreCase("Firefox")) {
			driver = new FirefoxDriver();
		}else if(browserName.equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();
		}
	}catch (Exception e) {
		Assert.fail("ERROR : OCCUR DURING BROWSER LAUNCH ");
	}
	driver.manage().window().maximize();
	return driver;
}

// URL Launch
protected static void launchUrl(String url) {
	try {
		driver.get(url);
	}catch (Exception e) {
	Assert.fail("ERROR : OCCUR DURING URL LAUNCH ");}
}

// SendKeys
protected static void passinput(WebElement element, String value) {
	try {
		element.sendKeys(value);
	}catch (Exception e) {
	Assert.fail("ERROR : OCCUR DURING VALUE PASSING ");
}
}


// CLICK
protected static void ClickOnElement(WebElement element) {
	try {
		element.click();
	}catch (Exception e) {
	Assert.fail("ERROR : OCCUR DURING ELEMENT CLICKING ");
}
}

 
}
}

//SELECT OPTION
protected static void selectOptions(WebElement element,String type,String Value) {
	try {
		Select select = new Select(element);
		if(type.equalsIgnoreCase("text")) {
			select.selectByVisibleText(Value);
		}else if (type.equalsIgnoreCase("index")) {
			select.selectByIndex(Integer.parseInt(Value));
		}else if (type.equalsIgnoreCase("Value")) {
			select.selectByValue(Value);
		}
	}catch (Exception e) {
	Assert.fail("ERROR : OCCUR DURING VALUE SELECTION");
}
}

//DESELECT OPTION
protected static void deselectOptions(WebElement element,String type,String Value) {
	try {
		Select select = new Select(element);
		if(type.equalsIgnoreCase("text")) {
			select.deselectByVisibleText(Value);
		}else if (type.equalsIgnoreCase("index")) {
			select.deselectByIndex(Integer.parseInt(Value));
		}else if (type.equalsIgnoreCase("Value")) {
			select.deselectByValue(Value);
		}
	}catch (Exception e) {
	Assert.fail("ERROR : OCCUR DURING VALUE SELECTION");
}
}
	
// WINDOW HANDLES
protected static void windowHandles(int num) {
	try {
		List<String> allwindow = new ArrayList(driver.getWindowHandles());
		driver.switchTo().window(allwindow.get(num));
	}catch(Exception e) {
	Assert.fail("ERROR : OCCUR DURING WINDOW HANDLES");
	}
}

// Navigate To
protected static void NavigateTo(String url) {
	try {
		driver.navigate().to(url);
	}catch (Exception e) {
		Assert.fail("ERROR : OCCUR DURING NAVIGATING TO DIFFERENT URL");
	}
}

// Navigate Back , Forward , Refresh
protected static void navigate(String action) {
    try {
        if (action.equalsIgnoreCase("back")) {
            driver.navigate().back();
        } else if (action.equalsIgnoreCase("forward")) {
            driver.navigate().forward();
        } else if (action.equalsIgnoreCase("refresh")) {
            driver.navigate().refresh();
        } else {
            Assert.fail("Invalid navigation action: " + action);
        }
    } catch (Exception e) {
        Assert.fail("Error during navigation action: " + action);
    }
}

// 1) Simple Alert
protected static void acceptAlert() {
	try {
		Alert alert = driver.switchTo().alert();
		alert.accept(); // ok
	}catch(Exception e) {
		Assert.fail("ERROR : UNABLE TO ACCEPT ALERT");
	}
}

// 2) Confirm Alert
protected static void confirmAlert() {
try {
	Alert alert = driver.switchTo().alert();
	alert.dismiss();
} catch (Exception e) {
	Assert.fail("ERROR : UNABLE TO DISMISS ALERT");
  }
}

// 3) Prompt Alert
protected static void promptAlert(String text) {
	try {
		Alert alert = driver.switchTo().alert();
		alert.sendKeys(text);
	}catch(Exception e) {
        Assert.fail("ERROR : UNABLE TO SEND TEXT TO ALERT");
	}
}

// Action 
protected static void mouseAction(WebElement element, String actionType) {
    try {
        Actions actions = new Actions(driver);

        if (actionType.equalsIgnoreCase("click")) {
            actions.click(element).perform();

        } else if (actionType.equalsIgnoreCase("doubleclick")) {
            actions.doubleClick(element).perform();

        } else if (actionType.equalsIgnoreCase("contextclick")) {
            actions.contextClick(element).perform();

        } else if (actionType.equalsIgnoreCase("movetoelement")) {
            actions.moveToElement(element).perform();

        } else {
            System.out.println("Invalid action type: " + actionType);
        }

    } catch (Exception e) {
        Assert.fail("ERROR: OCCURRED DURING ACTION CLASS METHOD");
    }
}


// Action - Drag & Drop
protected static void dragAndDrop(WebElement source, WebElement target) {
    try {
        Actions dd = new Actions(driver);
        dd.dragAndDrop(source, target).build().perform();
    } catch (Exception e) {
        Assert.fail("ERROR : UNABLE TO DRAG AND DROP");
    }
}

// Check Box
    protected static void checkBox(WebElement element) {
        try {
            if (!element.isSelected()) {
                element.click();
            }
        } catch (Exception e) {
            Assert.fail("ERROR : OCCUR DURING CHECKBOX CLICK");
        }
    }

 // Radio Button    
    protected static void radioButton(WebElement element) {
        try {
            if (!element.isSelected()) {
                element.click();
            }
        } catch (Exception e) {
            Assert.fail("ERROR : OCCUR DURING RADIO BUTTON CLICK");
        }
    }  
    
// Is Enable  
protected static boolean isEnabled(WebElement element) {
        try {
            return element.isEnabled();
        } catch (Exception e) {
            Assert.fail("ERROR : IS ENABLE FAILED");
            return false;
        }
    }

// Is Disabled
protected static boolean isDisplayed(WebElement element) {
    try {
        return element.isDisplayed();
    } catch (Exception e) {
        Assert.fail("ERROR : IS DISPLAYED FAILED");
        return false;
    }
}

// Is Selected
protected static boolean isSelected(WebElement element) {
    try {
        return element.isSelected();
    } catch (Exception e) {
        Assert.fail("ERROR : IS SELECTED FAILED");
        return false;
    }
}

// Java Executor 
protected static void scrollDown(int value) {
    try {
    	JavascriptExecutor  js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,500)");
    } catch (Exception e) {
        Assert.fail("ERROR : OCCUR DURING SCROLL DOWN");
    }
}

protected static void scrollUp(int value) {
    try {
    	JavascriptExecutor  js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,-300)");
    } catch (Exception e) {
        Assert.fail("ERROR : OCCUR DURING SCROLL UP");
    }
}


// Get Text

protected static String getText(WebElement element) {
    try {
        return element.getText();
    } catch (Exception e) {
        Assert.fail("Error while getting text from element");
        return null;
    }
}

//WAIT
protected static WebElement waitForVisibility(WebElement element) {
    try {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.visibilityOf(element));
    } catch (Exception e) {
        Assert.fail("ERROR : ELEMENT NOT VISIBLE WITHIN TIME");
        return null;
    }
}


protected static WebElement waitForClickable(WebElement element) {
    try {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.elementToBeClickable(element));
    } catch (Exception e) {
        Assert.fail("ERROR : ELEMENT NOT CLICKABLE WITHIN TIME");
        return null;
    }
}


//sendkeys
protected static void passinput1(WebElement element, String value) {
    try {
        if (value == null) {
            Assert.fail("ERROR : VALUE IS NULL – CHECK PROPERTY FILE KEY");
        }
        element.sendKeys(value);
    } catch (Exception e) {
        Assert.fail("ERROR : OCCUR DURING VALUE PASSING");
    }
    
 */
	
	public static WebDriver driver;

    // 1. Browser Launch
    protected static WebDriver launchBrowser(String browserName) {
        try {
            if (browserName.equalsIgnoreCase("chrome")) {
                driver = new ChromeDriver(); 
            } else if (browserName.equalsIgnoreCase("firefox")) {
                driver = new FirefoxDriver();
            } else if (browserName.equalsIgnoreCase("edge")) {
                driver = new EdgeDriver(); 
            }
            driver.manage().window().maximize(); 
        } catch (Exception e) {
            Assert.fail("ERROR: UNABLE TO LAUNCH THE BROWSER"); 
        }
        return driver;
    }

    // 2. Close Browser 
    protected static void closeBrowser() {
        try {
            driver.close(); 
        } catch (Exception e) {
            Assert.fail("ERROR: UNABLE TO CLOSE THE TAB");
        }
    }

    // 3. Quit Browser 
    protected static void quitBrowser() {
        try {
            driver.quit(); 
        } catch (Exception e) {
            Assert.fail("ERROR: UNABLE TO QUIT THE BROWSER");
        }
    }

    // 4. Navigate To URL
    protected static void navigateTo(String url) {
        try {
            driver.navigate().to(url); 
        } catch (Exception e) {
            Assert.fail("ERROR: UNABLE TO NAVIGATE");
        }
    }

    // 5. Navigate Back
    protected static void navigateBack() {
        try {
            driver.navigate().back(); 
        } catch (Exception e) {
            Assert.fail("ERROR: UNABLE TO NAVIGATE BACK");
        }
    }

    // 6. Navigate Forward
    protected static void navigateForward() {
        try {
            driver.navigate().forward(); 
        } catch (Exception e) {
            Assert.fail("ERROR: UNABLE TO NAVIGATE FORWARD");
        }
    }

    // 7. Refresh Page
    protected static void navigateRefresh() {
        try {
            driver.navigate().refresh(); 
        } catch (Exception e) {
            Assert.fail("ERROR: UNABLE TO REFRESH");
        }
    }

    // 8. Get URL
    protected static void getUrl(String url) {
        try {
            driver.get(url); 
        } catch (Exception e) {
            Assert.fail("ERROR: UNABLE TO OPEN URL");
        }
    }

    // 9. Alerts Handling
    protected static void handleAlert(String action, String text) {
        try {
            Alert alert = driver.switchTo().alert();
            if (action.equalsIgnoreCase("accept")) {
                alert.accept(); 
            } else if (action.equalsIgnoreCase("dismiss")) {
                alert.dismiss(); 
            } else if (action.equalsIgnoreCase("sendKeys")) {
                alert.sendKeys(text); 
            }
        } catch (Exception e) {
            // Assert fail aagum munne error message print panni paarunga
            System.out.println("Alert Exception: " + e.getMessage());
            Assert.fail("ERROR:UNABLE TO HANDLE ALERT");
        }
    }

    // 10. Actions (Mouse and Keyboard)
    protected static void actionMethods(WebElement element, String type) {  //Type generic 
        try {
            Actions a = new Actions(driver);
            if (type.equalsIgnoreCase("move")) {
                a.moveToElement(element).perform(); 
            } else if (type.equalsIgnoreCase("click")) {
                a.click(element).perform(); 
            } else if (type.equalsIgnoreCase("doubleClick")) {
                a.doubleClick(element).perform(); 
            } else if (type.equalsIgnoreCase("contextClick")) {
                a.contextClick(element).perform(); 
            }
        } catch (Exception e) {
            Assert.fail("ERROR: ACTION CLASS ERROR");
        }
    }
	
 // 11. Frames
    protected static void switchFrame(String type, Object value) {
        try {
            if (type.equalsIgnoreCase("index")) {
                driver.switchTo().frame((Integer) value); // Index vechu frame ku porom
            } else if (type.equalsIgnoreCase("id")) {
                driver.switchTo().frame((String) value); // ID vechu frame ku porom
            } else if (type.equalsIgnoreCase("element")) {
                driver.switchTo().frame((WebElement) value); // Element vechu frame ku porom
            }
        } catch (Exception e) {
            Assert.fail("ERROR: UNABLE TO SWITCH THE FRAME");
        }
    }

    // Exit from Frame
    protected static void exitFrame() {
        try {
            driver.switchTo().defaultContent(); // Moththama veliya main page-ku vara
        } catch (Exception e) {
            Assert.fail("ERROR: UNABLE TO EXIT THE FRAME");
        }
    }
    
    // 12. Robot Class (Keyboard Events)
    protected static void robotKeyPress() {
        try {
            Robot r = new Robot();
            r.keyPress(KeyEvent.VK_ENTER); // Enter key-ah press panrom
            r.keyRelease(KeyEvent.VK_ENTER); // Key-ah release panrom
        } catch (Exception e) {
            Assert.fail("ERROR: ROBOT CLASS NOT WORKING");
        }
    }

    // 13. Window Handles
    protected static void switchWindow(int index) {
        try {
            Set<String> allIds = driver.getWindowHandles(); // Ella window ID-ayum edukrom
            String[] arrayIds = allIds.toArray(new String[0]);
            driver.switchTo().window(arrayIds[index]); // Specific window-ku switch panrom
        } catch (Exception e) {
            Assert.fail("ERROR: UNABLE TO SWITCH WINDOW");
        }
    }

    // 14. Drop Down
    protected static void dropDown(WebElement element, String type, String value) {
        try {
            Select s = new Select(element);
            if (type.equalsIgnoreCase("value")) {
                s.selectByValue(value); 
            } else if (type.equalsIgnoreCase("text")) {
                s.selectByVisibleText(value); 
            } else if (type.equalsIgnoreCase("index")) {
                s.selectByIndex(Integer.parseInt(value)); 
            }
        } catch (Exception e) {
            Assert.fail("ERROR: Dropdown selection failed");
        }
    }

    // 15. Check box
    protected static void checkBox(WebElement element) {
        try {
            if (!element.isSelected()) {
                element.click(); // Select aagalena click panni select panrom
            }
        } catch (Exception e) {
            Assert.fail("ERROR: UMABLE TO CLICK CHECKBOX");
        }
    }

    // 16, 17, 18. Element States (Enabled, Displayed, Selected)
    protected static boolean checkStatus(WebElement element, String type) {
        try {
            if (type.equalsIgnoreCase("enabled")) return element.isEnabled();
            if (type.equalsIgnoreCase("displayed")) return element.isDisplayed();
            if (type.equalsIgnoreCase("selected")) return element.isSelected();
        } catch (Exception e) {
            Assert.fail("ERROR: UNABLE TO CHECL THE STATUS");
        }
        return false;
    }

    // 19. Get Options
    protected static List<WebElement> getAllOptions(WebElement element) {
        try {
            Select s = new Select(element);
            return s.getOptions(); 
        } catch (Exception e) {
            Assert.fail("ERROR: UNABLE TO GET THE OPTIONS");
            return null;
        }
    }

    // 20. Get Title
    protected static String getTitle() {
        try {
            return driver.getTitle(); 
        } catch (Exception e) {
            Assert.fail("ERROR:UNABLE TO GET THE TITLE");
            return null;
        }
    }

    // 21. Get Current URL
    protected static String getCurrentUrl() {
        try {
            return driver.getCurrentUrl(); 
        } catch (Exception e) {
            Assert.fail("ERROR: UNABLE TO GET THE URL");
            return null;
        }
    }

    // 22. Get Text
    protected static String getText(WebElement element) {
        try {
            return element.getText(); // Element-la iruka text-ah edukrom
        } catch (Exception e) {
            Assert.fail("ERROR: UMABLE TO GET THE TEXT");
            return null;
        }
    }

    // 23. Get Attribute
    protected static String getAttribute(WebElement element, String attrName) {
        try {
            return element.getAttribute(attrName); // Element-oda attribute value edukrom
        } catch (Exception e) {
            Assert.fail("ERROR: UNABLE TO GET THE ATTRIBUTE");
            return null;
        }
    }

    // 24. Explicit Wait
    protected static void waitVisibility(WebElement element) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
            wait.until(ExpectedConditions.visibilityOf(element)); 
        } catch (Exception e) {
            Assert.fail("ERROR: UNABLE TO GET THE ELEMENT");
        }
    }

    // 25. Take Screenshot
    protected static void takeScreenshot(String name) {
        try {
            TakesScreenshot ts = (TakesScreenshot) driver;
            File source = ts.getScreenshotAs(OutputType.FILE);
            File dest = new File("C:\\Users\\niru\\eclipse-workspace\\IPT_Selenium\\Snap\\demoblaze.png");
            FileHandler.copy(source, dest); 
        } catch (Exception e) {
            Assert.fail("ERROR: UNABLE TO TAKE THE SCREENSHOT");
        }
    }

    // 26. Scroll Down
    protected static void scrollDown() {
        try {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("window.scrollBy(0, 500)"); // (+) Positive Y axis
        } catch (Exception e) {
            Assert.fail("ERROR: Scroll Down panna mudiyala");
        }
    }
    
    //Scroll Up
    protected static void scrollUp() {
        try {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("window.scrollBy(0, -500)"); // (-) Negative Y axis
        } catch (Exception e) {
            Assert.fail("ERROR: Scroll Up panna mudiyala");
        }
    }
    
    //scroll right (Horizontal page)
    protected static void scrollRight() {
        try {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("window.scrollBy(500, 0)"); // (+) Positive X axis
        } catch (Exception e) {
            Assert.fail("ERROR: Scroll Right panna mudiyala");
        }
    }
    
    // Scroll Left (Horizontal page)
    protected static void scrollLeft() {
        try {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("window.scrollBy(-500, 0)"); // (-) Negative X axis
        } catch (Exception e) {
            Assert.fail("ERROR: Scroll Left panna mudiyala");
        }
    }
    // 27. SendKeys
    protected static void passInput(WebElement element, String input) {
        try {
            element.sendKeys(input); // Puthiya text-ah type panrom
        } catch (Exception e) {
            Assert.fail("ERROR: UNABLE TO PASS THE INPUT");
        }
    }

    
    // 28, 29. Selected Options
    protected static void selectedOptions(WebElement element, String type) {
        try {
            Select s = new Select(element);
            if (type.equalsIgnoreCase("first")) {
                System.out.println(s.getFirstSelectedOption().getText()); // Modhal-la select aanatha print panrom
            } else if (type.equalsIgnoreCase("all")) {
                List<WebElement> allSelected = s.getAllSelectedOptions(); // Ella select aanatha edukrom
                for (WebElement webElement : allSelected) {
                    System.out.println(webElement.getText());
                }
            }
        } catch (Exception e) {
            Assert.fail("ERROR: UNABLE TO GET THE Selected option");
        }
    }

    // 30. Is Multiple
    protected static boolean isMultiple(WebElement element) {
        try {
            Select s = new Select(element);
            return s.isMultiple(); // Dropdown multiple-ah nu check panrom
        } catch (Exception e) {
            Assert.fail("ERROR: Multiple check fail");
            return false;
        }
    }

    // 31. Click
    protected static void clickOnElement(WebElement element) {
        try {
            element.click(); // Element-ah click panrom
        } catch (Exception e) {
            Assert.fail("ERROR: UNABLE TO CLICK THE ELEMENT");
        }
    }

    // 32. Radio Button
    protected static void radioButton(WebElement element) {
        try {
            if (!element.isSelected()) {
                element.click(); // Select aagala na radio button click panrom
            }
        } catch (Exception e) {
            Assert.fail("ERROR: Radio button click fail");
        }
    }

    // 33. JavaScript Executor All Methods
    protected static void jsMethods(WebElement element, String type) {
        try {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            if (type.equalsIgnoreCase("click")) {
                js.executeScript("arguments[0].click();", element); // JS click panrom
            } else if (type.equalsIgnoreCase("scrollIntoView")) {
                js.executeScript("arguments[0].scrollIntoView();", element); // Element varaikum scroll panrom
            }
        } catch (Exception e) {
            Assert.fail("ERROR: JS executor fail");
        }
    }  
    
 // URL Launch
    protected static void launchUrl(String url) {
    	try {
    		driver.get(url);
    	}catch (Exception e) {
    	Assert.fail("ERROR : OCCUR DURING URL LAUNCH ");}
    }


    
   //  QUIT BROWSER
    protected static void browserTermination() {
    	try {
    		driver.quit();
    	}catch (Exception e) {
    	Assert.fail("ERROR : OCCUR DURING BROWSER TERMINATION ");
}

    }
}
