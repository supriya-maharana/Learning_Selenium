package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Selenium_011 {
    public static void main(String[] args){
        WebDriver driver =new ChromeDriver();


        driver.get("https://rahulshettyacademy.com/locatorspractice/");
        driver.findElement(By.id("inputUsername")).sendKeys("rahul");
        driver.findElement(By.name("inputPassword")).sendKeys("hello123");
        driver.findElement(By.className("signInBtn")).click();
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println(driver.findElement(By.cssSelector("p.error")).getText());
        driver.findElement(By.linkText("Forgot your password?")).click();
        driver.findElement(By.xpath("//input[@placeholder='Name']")).sendKeys("John");//attribute
        driver.findElement(By.cssSelector("input[placeholder='Email']")).sendKeys("John@email.com");//attribute
        driver.findElement(By.xpath("//input[@type='text'][2]")).clear();//index
        driver.findElement(By.cssSelector("input[type='text']:nth-child(3)")).sendKeys("John@email.com");
        driver.findElement(By.xpath("//form/input[3]")).sendKeys("78978547676");
        driver.findElement(By.cssSelector(".reset-pwd-btn")).click();
        System.out.println(driver.findElement(By.cssSelector("form p")).getText());//parents child

    }
}
