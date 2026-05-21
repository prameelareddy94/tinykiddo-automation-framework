package com.prameela.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.prameela.base.BaseTest;
import com.prameela.pages.HomePage;
import com.prameela.pages.LoginPage;
import com.prameela.utils.ConfigReader;
import com.prameela.utils.WaitUtils;

public class LoginTest extends BaseTest {

    @Test
    public void verifyLoginFlow() throws InterruptedException {

        // Create HomePage object
        HomePage home = new HomePage(driver);

        // Handle popup
        home.handlePopup();

        // Click Login button
        home.clickLogin();

        // Wait until URL contains login
        WaitUtils.waitForUrlContains(driver, "login");

        // Validate login page opened
        String loginUrl = driver.getCurrentUrl();

        System.out.println("Current Login URL: " + loginUrl);

        Assert.assertTrue(loginUrl.contains("login"));

        System.out.println("Login page navigation verified");

        // Create LoginPage object
        LoginPage login = new LoginPage(driver);

        // Click Email & Password option
        login.clickEmailPasswordOption();

        // Enter Email
        login.enterEmail(ConfigReader.getProperty("email"));

        // Enter Password
        login.enterPassword(ConfigReader.getProperty("password"));

        // Click Sign In
        login.clickSignIn();

        // Temporary wait for observation
        Thread.sleep(5000);

        // Wait until URL contains account
        WaitUtils.waitForUrlContains(driver, "account");

        // Validate successful login
        String accountUrl = driver.getCurrentUrl();

        System.out.println("Current Account URL: " + accountUrl);

        Assert.assertTrue(accountUrl.contains("account"));

        System.out.println("Login successful - Account page opened");

        System.out.println("Login flow executed successfully");
    }
}