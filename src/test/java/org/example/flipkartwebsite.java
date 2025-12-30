package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class flipkartwebsite {

    WebDriver driver = new ChromeDriver();

    @BeforeTest
    public void before_test(){

        driver.get("https://www.flipkart.com/search");
        driver.manage().window().maximize();
    }

    @Test
    public void Functionality_test() throws InterruptedException {

        WebDriverWait wait = new WebDriverWait(driver , Duration.ofSeconds(10));


WebElement searchbox = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name=\"q\"]")));

        WebElement search = driver.findElement(By.xpath("//input[@name=\"q\"]"));
        search.sendKeys("iphone");

        List<WebElement> svgelements = driver.findElements(By.xpath("//*[name()='svg']"));
        svgelements.get(0).click();

        Thread.sleep(5000);


    }
}
