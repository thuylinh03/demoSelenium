package com.example;

import org.junit.jupiter.api.Test;

import com.example.core.BasePage;
import com.example.core.BaseTest;
import com.example.pages.LoginPage;

public class LoginPageTest extends BaseTest{
    @Test
    public void loginTest(){
        BasePage loginPage = new BasePage(driver);
        // loginPage.openPage();
    }
}
