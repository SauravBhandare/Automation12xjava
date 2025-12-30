package org.example.Project6AwesomeQApage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.time.Duration;

public class Makemytrip {

    WebDriver driver = new ChromeDriver();

    @BeforeTest
    public void Before_Test() {
        driver.get("https://www.makemytrip.com/");
        driver.manage().window().maximize();

    }

    @Test
    public void functional_test() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));


      WebElement phone_no = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@class=\"font14 fullWidth\"]")));
      phone_no.sendKeys("9898789");

     WebElement continue_button = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@class=\"capText font16\"]")));
     continue_button.click();

     WebElement validation = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("By.xpath(\"//*[contains(text(),'Invalid phone number')]\")\n")));

        Assert.assertTrue(
                validation.getText().contains("Invalid phone number")
        );





    }
    @AfterTest
    public void After_test(){

        driver.close();
    }

}
