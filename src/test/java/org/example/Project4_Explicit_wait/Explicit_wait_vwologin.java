package org.example.Project4_Explicit_wait;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class Explicit_wait_vwologin {

    @Test
    public void explicit_wait_test() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://app.vwo.com/#/login");
        driver.manage().window().maximize();
        Thread.sleep(2000);

        WebElement email= driver.findElement(By.xpath("//input[@type=\"email\"]"));
        email.sendKeys("test@yopmail.com");

        WebElement password= driver.findElement(By.xpath("//input[@type=\"password\"]"));
        password.sendKeys("123456");


        WebElement login_button = driver.findElement(By.xpath("//button[@type=\"submit\"]"));
        login_button.click();


        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class=\"notification-box-description\"]")));


        WebElement error_message = driver.findElement(By.xpath("//div[@class=\"notification-box-description\"]"));
        Assert.assertEquals(error_message.getText(),"Your email, password, IP address or location did not match");

        driver.close();



    }
}
