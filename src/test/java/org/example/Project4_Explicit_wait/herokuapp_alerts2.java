package org.example.Project4_Explicit_wait;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import java.time.Duration;

public class herokuapp_alerts2 {

    @Test
    public void test_alerts() {

        WebDriver driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/javascript_alerts");
        driver.manage().window().maximize();


        WebElement button1 = driver.findElement(By.xpath("//button[@onclick=\"jsConfirm()\"]"));
button1.click();

        WebDriverWait wait = new WebDriverWait(driver , Duration.ofSeconds(10));

        Alert alert = wait.until(ExpectedConditions.alertIsPresent());

        alert.accept();

        System.out.println("Test is passed");
    }
}
