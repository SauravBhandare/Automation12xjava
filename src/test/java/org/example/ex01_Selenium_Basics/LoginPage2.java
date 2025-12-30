package org.example.ex01_Selenium_Basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginPage2 {

    //Username: student
    //Password: Password123

    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://practicetestautomation.com/practice-test-login/");
        driver.manage().window().maximize();
        Thread.sleep(1000);
        driver.findElement(By.id("username")).sendKeys("student");
        Thread.sleep(1000);
        driver.findElement(By.name("password")).sendKeys("Password123");
        Thread.sleep(1000);
        driver.findElement(By.id("submit")).click();
        Thread.sleep(3000);

    }
}
