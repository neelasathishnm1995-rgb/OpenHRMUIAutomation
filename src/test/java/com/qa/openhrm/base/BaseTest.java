package com.qa.openhrm.base;

import com.qa.openhrm.factory.DriverFactory;
import com.qa.openhrm.pages.LoginPage;
import com.qa.openhrm.pages.ResultsPage;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

import java.util.Properties;

public class BaseTest {

    WebDriver  driver;
    DriverFactory df;
    protected Properties prop;
    protected LoginPage loginpage;
    protected ResultsPage resultsPage;


    @BeforeTest
    public void setup()
    {
        df=new DriverFactory();
        prop=df.initprop();
        driver=df.initDriver(prop);
        loginpage=new LoginPage(driver);
        resultsPage=new ResultsPage(driver);

    }

    @AfterTest
    public void tearDown()
    {
        //driver.quit();
    }

}
