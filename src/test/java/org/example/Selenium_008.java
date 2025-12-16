package org.example;

import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

public class Selenium_008 {
    public static void main(String[] args) {
        EdgeDriver driver =new EdgeDriver();
        driver.get("https://sdet.live");
        driver.close();

        //close the current browser window-not the full browser
        //closed the window,session id!=null,Error-Invalid Session id
        driver.quit();

        //close all the session/windows & stop the browser
        //driver.quit();   //closed all the window & session =null,
        //Error-Session id is null

    }
}
