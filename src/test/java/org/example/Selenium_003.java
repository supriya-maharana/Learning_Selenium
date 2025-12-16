package org.example;

import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class Selenium_003 {
    @Test
    public void Test_001()
    {
        EdgeDriver Driver=new EdgeDriver();
        Driver.get("https://sdet.live");
        Driver.quit();
    }
}
