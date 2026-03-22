package com.example.pages;

import java.sql.Driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.example.core.BasePage;

public class PythonPage extends BasePage {
    protected String python = "python/default.asp";
     
    public PythonPage(WebDriver driver){
        super(driver);
    }

    public void openPage(){
        openPage(python);
    }

    

}
