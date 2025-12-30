package org.example.Project2HRLogin;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class OrangeHRLogin_Page {

    @Test
    public void Test_Login_Orange() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://awesomeqa.com/hr/");
        driver.manage().window().maximize();
Thread.sleep(1000);

        WebElement Orange_username = driver.findElement(By.xpath("//input[@name=\"username\"]"));
        Orange_username.sendKeys("admin");
        Thread.sleep(1000);

        WebElement Orange_password = driver.findElement(By.xpath("//input[@type=\"password\"]"));
        Orange_password.sendKeys("Hacker@4321");
        Thread.sleep(1000);

        WebElement Login_button = driver.findElement(By.xpath("//button[normalize-space()=\"Login\"]"));
        Login_button.click();
        Thread.sleep(2000);

        WebElement h6 = driver.findElement(By.xpath("//h6[normalize-space()=\"PIM\"]"));

        Assert.assertEquals(h6.getText(),"PIM" );
        Thread.sleep(2000);

        driver.close();


    }
}
