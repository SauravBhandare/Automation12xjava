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

public class herokuapp_alerts {

    @Test
    public void test_alerts(){

        WebDriver driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/javascript_alerts");
        driver.manage().window().maximize();

       // WebElement button1= driver.findElement(By.xpath("//button[@onclick=\"jsAlert()\"]"));
        //button1.click();

      //  WebElement button2= driver.findElement(By.xpath("//button[@onclick=\"jsConfirm()\"]"));
        //button2.click();

        WebElement button3 = driver.findElement(By.xpath("//button[@onclick=\"jsPrompt()\"]"));
   button3.click();

        WebDriverWait wait = new WebDriverWait(driver , Duration.ofSeconds(10));

        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.sendKeys("Saurav");
        alert.accept();

       String result = driver.findElement(By.xpath("//p[@id=\"result\"]")).getText();
        System.out.println(result);

    }
}
