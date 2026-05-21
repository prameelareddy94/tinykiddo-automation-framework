package com.prameela.tests;

import org.testng.annotations.Test;

import com.prameela.base.BaseTest;
import com.prameela.pages.HomePage;

public class HomeTest extends BaseTest {

    @Test
    public void verifyLoginNavigation() {

        HomePage home = new HomePage(driver);

        home.openWebsite();

        home.clickLogin();

        System.out.println("Login button clicked successfully");
    }
}