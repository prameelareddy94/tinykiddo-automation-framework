package com.prameela.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.prameela.base.BaseTest;
import com.prameela.pages.GooglePage;

public class GoogleTest extends BaseTest {

    @Test
    public void verifyGoogleSearch() {

        GooglePage page = new GooglePage(driver);

        page.openGoogle();
        
        page.search("Selenium");

        String title = page.getPageTitle();

        System.out.println("Page Title: " + title);

        Assert.assertTrue(title.contains("Google"));
    }
}