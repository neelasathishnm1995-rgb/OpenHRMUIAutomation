package com.qa.openhrm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    private WebDriver driver;

    //Private locators
    private final By name= By.name("username");
    private final By password= By.name("password");
    private final By loginButton= By.xpath("//button[@type='submit']");
    private final By errorMessage= By.xpath("//p[text()='CSRF token validation failed']");
    public LoginPage(WebDriver driver)
    {
        this.driver=driver;
    }

    public String getLoginpageTitle()
    {
        String title=driver.getTitle();
        System.out.println(title);
        return title;
    }
    public String getLoginpageUrl()
    {
        String url=driver.getCurrentUrl();
        System.out.println(url);
        return url;
    }
    public String doLogin(String username,String passcred)
    {
        driver.findElement(name).sendKeys(username);
        driver.findElement(password).sendKeys(passcred);
        driver.findElement(loginButton).click();
        return driver.getTitle();
    }

    public String doInvalidLogin(String username,String passcred)
    {
        driver.findElement(name).sendKeys(username);
        driver.findElement(password).sendKeys(passcred);
        driver.findElement(loginButton).click();
        String errorMesg=driver.findElement(errorMessage).getText();
        return errorMesg;
    }
}
