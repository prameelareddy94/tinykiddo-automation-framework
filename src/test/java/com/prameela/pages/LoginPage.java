package com.prameela.pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import com.prameela.utils.WaitUtils;


public class LoginPage {

    WebDriver driver;

    // Constructor
    public LoginPage(WebDriver driver) {

        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // Email & Password option
    @FindBy(xpath = "//button[contains(.,'Email')]")
    WebElement emailPasswordOption;

    // Email field
    @FindBy(id = "email")
    WebElement emailField;

    // Password field
    @FindBy(id = "password")
    WebElement passwordField;
    
    // SignIn button
    @FindBy(xpath = "//button[text()='Sign In']")
    WebElement signInButton;

    // Methods

    public void clickEmailPasswordOption() {

        WaitUtils.waitForVisibility(driver, emailPasswordOption);

        WaitUtils.clickUsingJS(driver, emailPasswordOption);

        System.out.println("Email & Password option clicked");
    }

    public void enterEmail(String email) {
    	
    	WaitUtils.waitForVisibility(driver, emailField);

        emailField.sendKeys(email);
    }

    public void enterPassword(String password) {
    	
    	WaitUtils.waitForVisibility(driver, passwordField);

        passwordField.sendKeys(password);
    }
    public void clickSignIn() throws InterruptedException {

        WaitUtils.waitForVisibility(driver, signInButton);

        System.out.println("Sign In button displayed: " + signInButton.isDisplayed());

        System.out.println("Sign In button enabled: " + signInButton.isEnabled());

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript(
                "arguments[0].style.border='3px solid red'",
                signInButton);

        Thread.sleep(2000);

        signInButton.click();

        System.out.println("Sign In button clicked successfully");
    }
}