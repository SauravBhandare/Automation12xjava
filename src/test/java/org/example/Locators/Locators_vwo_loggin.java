package org.example.Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Locators_vwo_loggin {

    @Test
    public void test_login_page_vwo() throws InterruptedException {
       WebDriver driver = new ChromeDriver();
       driver.get("https://app.vwo.com/");
       driver.manage().window().maximize();
       Thread.sleep(2000);

        WebElement enter_username = driver.findElement(By.id("login-username"));
        enter_username.sendKeys("saurav");
        Thread.sleep(1000);

        WebElement enter_password = driver.findElement(By.name("password"));
        enter_password.sendKeys("pass@1234");
        Thread.sleep(1000);

        //driver.findElement(By.xpath("//*[@id=\"js-login-form\"]/ul/li[5]/div/label/span[2]/svg[1]/use")).click();
        //Thread.sleep(1000);

        driver.findElement(By.id("js-login-btn")).click();
        Thread.sleep(3000);


        WebElement verify_error_msg = driver.findElement(By.id("js-notification-box-msg"));
        System.out.println("verify_error_msg");

        Assert.assertEquals(verify_error_msg.getText(),"Your email, password, IP address or location did not match");
        Thread.sleep(1000);

        driver.close();
    }
}
