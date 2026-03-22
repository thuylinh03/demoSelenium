package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import com.example.core.BaseTest;
import com.example.pages.HomePage;

public class HomePageTest extends BaseTest {
    @Test
    public void homePageTest() {
        HomePage homePage = new HomePage(driver);
        homePage.openPage();

        // homePage.clickSignIn();
        homePage.clickCreateAccount();

        String expectedText = "Create account";
        String actualText = homePage.getCreateAccountButtonText();

        assertEquals(expectedText, actualText, "Text cua nut Create Account khong dung");
    }
}
