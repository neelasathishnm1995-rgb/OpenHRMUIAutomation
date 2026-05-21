package com.qa.openhrm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ResultsPage {
    private WebDriver driver;
    private final By search = By.xpath("//input[@placeholder='Search']");
    private final By SearchResult=By.xpath("Dashboard");


    public ResultsPage(WebDriver driver)
    {
        this.driver=driver;
    }

    public String doSearch(String searchKey)
    {
        driver.findElement(search).sendKeys(searchKey);
        return driver.findElement(SearchResult).getText();

    }
}
