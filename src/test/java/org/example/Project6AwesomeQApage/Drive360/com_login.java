package org.example.Project6AwesomeQApage.Drive360;

import io.qameta.allure.internal.shadowed.jackson.annotation.JsonIgnore;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.time.Duration;

public class com_login {


    WebDriver driver = new ChromeDriver();

    @BeforeTest
    public void Before_Test() {
        driver.get("https://www.idrive360.com/enterprise/login");
        driver.manage().window().maximize();

    }
    @Test
    public void function_flow() throws InterruptedException {


        WebDriverWait wait = new WebDriverWait( driver, Duration.ofSeconds(3));
wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id=\"username\"]")));

        WebElement username = driver.findElement(By.xpath("//input[@id=\"username\"]"));
        username.sendKeys("saurav07@yopmail.com");

        WebElement password = driver.findElement(By.xpath("//input[@id=\"password\"]"));
        password.sendKeys("Pass@1234");

        WebElement checkbox_select = driver.findElement(By.xpath("//span[@class=\"id-checkmark\"]"));
        checkbox_select.click();

        WebElement Signin_button = driver.findElement(By.xpath("//button[@type=\"submit\"]"));
        Signin_button.click();


        WebDriverWait wait1 = new WebDriverWait( driver, Duration.ofSeconds(28));
        wait1.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("My Account"))).click();


        //WebDriverWait wait2 = new WebDriverWait(driver , Duration.ofSeconds(5));
       // wait2.until(ExpectedConditions.visibilityOfElementLocated(By.id("upgradeAccount"))).click();




    }

    @AfterTest
    public void After_test(){

        driver.close();
    }
}
