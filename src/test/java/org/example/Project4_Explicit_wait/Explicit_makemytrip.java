package org.example.Project4_Explicit_wait;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import java.sql.Driver;
import java.time.Duration;

@Test
public class Explicit_makemytrip {
    public void makemytrip_test() throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.get("https://www.makemytrip.com/");
        driver.manage().window().maximize();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath("//span[@data-cy=\"closeModal\"]")));

        WebElement icon = driver.findElement(By.xpath("//span[@data-cy=\"closeModal\"]"));
        icon.click();

        Thread.sleep(2000);
        driver.close();


    }

}
