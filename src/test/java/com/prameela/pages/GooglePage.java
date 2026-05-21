package com.prameela.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class GooglePage {

    WebDriver driver;

    // Constructor
    public GooglePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // Locators
    @FindBy(name = "q")
    WebElement searchBox;

    // Actions
    public void openGoogle() {
        driver.get("https://www.google.com");
    }

    public void search(String text) {
        searchBox.sendKeys(text);
        searchBox.submit();
    }

    public String getPageTitle() {
        return driver.getTitle();
    }
}