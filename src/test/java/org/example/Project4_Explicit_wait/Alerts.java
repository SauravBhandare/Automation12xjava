package org.example.Project4_Explicit_wait;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.time.Duration;

public class Alerts {

    WebDriver driver = new ChromeDriver();

    @BeforeTest
    public void before_test(){

        driver.get("https://the-internet.herokuapp.com/javascript_alerts");
        driver.manage().window().maximize();
    }


    @Test
    public void Test_functionality(){
        driver.findElement(By.xpath("//button[@onclick=\"jsPrompt()\"]")).click();

        org.openqa.selenium.Alert alert = driver.switchTo().alert();

        alert.sendKeys("Saurav");

        alert.accept();





    }

    @AfterTest
    public void close_test(){
        driver.close();
    }
}
