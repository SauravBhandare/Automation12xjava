package org.example.Project3_drive360Login;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Drive360_Login {

    @Test
    public void test_login_page() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.idrive360.com/enterprise/login");
        driver.manage().window().maximize();
        Thread.sleep(3000);

        WebElement username = driver.findElement(By.xpath("//input[@id=\"username\"]"));
        username.sendKeys("augtest_040823@idrive.com");
        Thread.sleep(1000);

        WebElement password = driver.findElement(By.xpath("//input[@type=\"password\"]"));
        password.sendKeys("123456");
        Thread.sleep(1000);

        WebElement signin_button = driver.findElement(By.xpath("//button[normalize-space()=\"Sign in\"]"));
        signin_button.click();
        Thread.sleep(7000);


       WebElement match_text = driver.findElement(By.xpath("//h5[@class=\"id-card-title\"]"));
        Assert.assertEquals(match_text.getText(),"Your free trial has expired!");


    }
}
