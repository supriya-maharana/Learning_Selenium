package org.example;

import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Selenium_002 {
    public static void main(String[] args) {
        EdgeDriver FD=new EdgeDriver();
        FD.get("https://app.vwo.com");
        FD.quit(); //close the driver instance created.
    }
}
