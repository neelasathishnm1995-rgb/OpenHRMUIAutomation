package com.qa.openhrm.factory;

import com.qa.openhrm.exceptions.BrowserException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

public class DriverFactory {

    WebDriver driver;
    Properties prop;

    public WebDriver initDriver(Properties prop)
    {
        String browserName=prop.getProperty("browser");
        switch (browserName.toLowerCase().trim())
        {
            case "chrome":
                driver=new ChromeDriver();
                break;
            case "firefox":
                break;
            default:
                System.out.println("pls pass valid browser");
                throw new BrowserException("---INVALID BROWSER___");
        }
        driver.get(prop.getProperty("url"));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        return driver;
    }

    public Properties initprop()
    {
        prop=new Properties();
        try {
            FileInputStream ip =new FileInputStream("./src/test/resources/config/config.properties");
            prop.load(ip);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return prop;

    }


}
