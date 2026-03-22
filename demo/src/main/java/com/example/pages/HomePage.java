package com.example.pages;

import org.openqa.selenium.WebDriver;
import com.example.core.BasePage;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;

public class HomePage extends BasePage {
    protected String home = "/";
     
    public HomePage(WebDriver driver){
        super(driver);
    }

    public void openPage(){
        openPage(home);
    }

    public void clickSignIn(){
        WebElement buttonSignIn = driver.findElement(By.xpath("//div[@id=\"tnb-login-btn\"]//span[1]"));
        onClick(buttonSignIn);

        WebElement clickResgister = driver.findElement(By.xpath("//div[@id=\"tnb-login-dropdown-loginForm\"]//a"));
        onClick(clickResgister);

        WebElement email = driver.findElement(By.xpath("//div[@id=\"tnb-signup-dropdown-signupForm\"]//form[@id=\"signupFormElement\"]//input[@autocomplete=\"email\"]"));
        String emailStr = "linhdtt172003@gmail.com";
        if (isValidEmail(emailStr)) {
            email.sendKeys(emailStr);
        } else {
            System.out.println("Email không đúng định dạng: " + emailStr);
        }

        WebElement firstName = driver.findElement(By.xpath("//div[@id=\"tnb-signup-dropdown-signupForm\"]//form[@id=\"signupFormElement\"]//input[@autocomplete=\"given-name\"]"));
        sendKeys(firstName, "Linh");

        WebElement lastName = driver.findElement(By.xpath("//div[@id=\"tnb-signup-dropdown-signupForm\"]//form[@id=\"signupFormElement\"]//input[@autocomplete=\"family-name\"]"));
        sendKeys(lastName, "Đặng");

        WebElement password = driver.findElement(By.xpath("//div[@id=\"tnb-signup-dropdown-signupForm\"]//form[@id=\"signupFormElement\"]//input[@autocomplete=\"new-password\"]"));
        String passwordStr = "Linh2003@";
        if (isValidPassword(passwordStr)) {
            password.sendKeys(passwordStr);
        } else {
            System.out.println("Password không hợp lệ: " + passwordStr);
        }

        WebElement confirmPassword = driver.findElement(By.xpath("//div[@id=\"tnb-signup-dropdown-signupForm\"]//button[@id=\"signup-toggle-password-visibility\"]"));
        onClick(confirmPassword);

        String acturePassword = getAttribute(password, "value");

        if(passwordStr.equals(acturePassword)){
            System.out.println("Password xác nhận khớp với password: " + acturePassword);
        } else {
            System.out.println("Password xác nhận không khớp với password: " + acturePassword);
        }

        WebElement checkbox = driver.findElement(By.xpath("//div[@id=\"tnb-signup-dropdown-signupForm\"]//input[@id=\"tnb-signup-email-consent\"]"));
        
        // if(isSelected(checkbox)){
        //     System.out.println("Checkbox đã được chọn");
        // } else {
        //     System.out.println("Checkbox chưa được chọn");
        //     onClick(checkbox);
        // }

        if(checkbox.isSelected()){
            System.out.println("Checkbox đã được chọn sau khi click");
            checkbox.click();
        } else {
            System.out.println("Checkbox vẫn chưa được chọn sau khi click");
        }

    }

    public void clickCreateAccount(){
        WebElement buttonSignIn = driver.findElement(By.xpath("//div[@id=\"tnb-login-btn\"]//span[1]"));
        onClick(buttonSignIn);

        WebElement clickResgister = driver.findElement(By.xpath("//div[@id=\"tnb-login-dropdown-loginForm\"]//a"));
        onClick(clickResgister);


        WebElement buttonCreateAccount = driver.findElement(By.xpath("//div[@id=\"tnb-signup-dropdown-signupForm\"]//button[@type=\"submit\"]"));
        onClick(buttonCreateAccount);

    }

    public String getCreateAccountButtonText() {
        WebElement textButtonCreate = driver.findElement(By.xpath("//div[@id=\"tnb-signup-dropdown-signupForm\"]//button[@type=\"submit\"]//span[@class=\"button-text\"]"));
        return getText(textButtonCreate);
    }

    private boolean isValidEmail(String email) {
        return email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    }

    private boolean isValidPassword(String password) {

        if(password == null){
            System.out.println("Password không được để trống");
            return false;
        }

        if(password.length() < 8){
            System.out.println("Password phải có ít nhất 8 ký tự");
            return false;
        }

        if(!password.matches(".*[A-Z].*")){
            System.out.println("Password phải chứa ít nhất một ký tự viết hoa");
            return false;
        }

        if(!password.matches(".*[a-z].*")){
            System.out.println("Password phải chứa ít nhất một ký tự viết thường");
            return false;
        }

        if(!password.matches(".*\\d.*")){
            System.out.println("Password phải chứa ít nhất một ký tự số");
            return false;
        }
        if(!password.matches(".*[@$!%*?&].*")){
            System.out.println("Password phải chứa ít nhất một ký tự đặc biệt");
            return false;
        }

        return true;

    }



    
    
}
