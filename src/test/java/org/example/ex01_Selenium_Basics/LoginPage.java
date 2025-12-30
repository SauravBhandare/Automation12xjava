package org.example.ex01_Selenium_Basics;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginPage {

   // URL: https://practice.expandtesting.com/login
   // Valid Username: practice
    // Valid Password: SuperSecretPassword!

    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://practice.expandtesting.com/login");
        driver.manage().window().maximize();
        Thread.sleep(1000);
        driver.findElement(By.name("username")).sendKeys("practice");
        Thread.sleep(1000);
        driver.findElement(By.id("password")).sendKeys("SuperSecretPassword!");
        Thread.sleep(1000);
        ((JavascriptExecutor) driver).executeScript("window.scrollBy(0, 200)");

        driver.findElement(By.name("submit-login")).click();
        Thread.sleep(1000);
        driver.findElement(By.id("examples-dropdown")).click();
        Thread.sleep(1000);
        driver.findElement(By.className("dropdown-item")).click();

        //driver.close();
    }
}


