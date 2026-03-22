package com.example.core;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BasePage {
    String url = "https://www.w3schools.com";
    protected WebDriver driver;

    public BasePage(WebDriver driver){
        this.driver = driver;
    }

    // Open page
    public void openPage(String path){
        if(path.startsWith("http")){
            driver.get(path);
        }else{
            driver.get(url + path);
        }
    }

    // Click on element
    public void onClick(WebElement element){
        element.click();
    }

    // Lấy title
    public String getTitle(){
        return driver.getTitle();
    }

    // Lấy text của element
    public String getText(WebElement element){
        return element.getText();
    }

    // Lấy URL hiện tại
    public String getCurrentUrl(){
        return driver.getCurrentUrl();
    }

    // Nhập text vào element
    public void sendKeys(WebElement element, String value){
        element.sendKeys(value);
    }

    // Kiểm tra element có hiển thị hay không
    public boolean isDisplayed(WebElement element){
        return element.isDisplayed();
    }

    // Kiểm tra element có thể thao tác hay không
    public boolean isEnabled(WebElement element){
        return element.isEnabled();
    }

    // Lấy giá trị attribute của element
    public String getAttribute(WebElement element, String attribute){
        return element.getAttribute(attribute);
    }

    // Lấy kích thước của element
    public int getSize(WebElement element){
        return element.getSize().getHeight();
    }

    // Chờ cho đến khi element hiển thị với timeout
    public int waitForElementVisible(WebElement element, int timeoutInSeconds){
        int elapsed = 0;
        while(elapsed < timeoutInSeconds){
            try{
                if(element.isDisplayed()){
                    return elapsed;
                }
            }catch(Exception e){
                // Element not found yet
            }
            try{
                Thread.sleep(1000);
            }catch(InterruptedException ie){
                // Ignore
            }
            elapsed++;
        }
        return -1; // Timeout
    }

    // Chờ cho đến khi element có thể thao tác với timeout
    public int waitForElementClickable(WebElement element, int timeoutInSeconds){
        int elapsed = 0;
        while(elapsed < timeoutInSeconds){
            try{
                if(element.isEnabled()){
                    return elapsed;
                }
            }catch(Exception e){
                // Element not found yet
            }
            try{
                Thread.sleep(1000);
            }catch(InterruptedException ie){
                // Ignore
            }
            elapsed++;
        }
        return -1; // Timeout
    }

    // Chọn giá trị trong dropdown theo visible text
    public void selectByVisibleText(WebElement element, String text){
        Select select = new Select(element);
        select.selectByVisibleText(text);
    }

    // public void selectFromCustomDropdown(WebElement dropdownTriger, String optionText){
    //     dropdownTriger.click(); // Mở dropdown

    //     WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    //     WebElement option = wait.until(ExpectedConditions.elementToBeClickable(
    //         By.xpath("//")
    //     ))

    // }

    // Scroll đến element
    public void scrollToElement(WebElement element){
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", element);
    }

    public boolean isSelected(WebElement element){
        return element.isSelected();
    }

    public void unSelected(WebElement checkbox){
        if(checkbox.isSelected()){
            checkbox.click();
        }
    }
}
