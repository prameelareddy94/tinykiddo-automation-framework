package com.prameela.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.prameela.utils.ConfigReader;
import com.prameela.utils.WaitUtils;




public class HomePage {

    WebDriver driver;

    public HomePage(WebDriver driver) {

        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    //Popup locator
    @FindBy(xpath = "//button[@aria-label='Close']")
    WebElement popupCloseButton;
    
    //overlay element
    @FindBy(xpath = "//div[contains(@class,'fixed inset-0 z-[200]')]")
    WebElement popupOverlay;
    
    // Login button
    @FindBy(xpath = "//a[@href='/login']")
    WebElement loginButton;

    // Open website
    public void openWebsite() {

    	driver.get(ConfigReader.getProperty("url"));
    }
    
    public void handlePopup() {

        try {

            Thread.sleep(3000);

            WaitUtils.waitForVisibility(driver, popupCloseButton);

            WaitUtils.clickUsingJS(driver, popupCloseButton);

            WaitUtils.waitForElementToDisappear(driver, popupOverlay);

            System.out.println("Popup closed successfully");

        } catch (Exception e) {

            System.out.println("Popup not displayed");
        }
    }
    // Click Login
    public void clickLogin() {

        WaitUtils.waitForVisibility(driver, loginButton);

        WaitUtils.clickUsingJS(driver, loginButton);

        System.out.println("Login button clicked successfully");
    }
    
}