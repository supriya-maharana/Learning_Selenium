package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Selenium_012 {
    //Open the app.vwo.com
    //we want to verify the title by using the TestNG assertion.

    @Test
    public void testVWOLoginpageTitle()
    {
        EdgeOptions edgeOptions=new EdgeOptions();
        edgeOptions.addArguments("--start-maximized");
        WebDriver driver=new ChromeDriver();
        driver.get("https://app.vwo.com");
        System.out.println(driver.getPageSource());
        Assert.assertEquals(driver.getTitle(),"Login - VWO");
        Assert.assertEquals(driver.getCurrentUrl(),"https://app.vwo.com/#/login");
        driver.quit();
    }
}
