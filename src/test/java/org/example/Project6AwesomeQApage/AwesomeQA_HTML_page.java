package org.example.Project6AwesomeQApage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import java.time.Duration;

public class AwesomeQA_HTML_page {


    WebDriver driver = new ChromeDriver();

    @BeforeTest
public void Before_Test() {
    driver.get("https://awesomeqa.com/practice.html");
    driver.manage().window().maximize();

}
        @Test
    public void TestHTMLPage_AwesomeQA(){

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(2));
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class=\"control-group\"]")));

            WebElement username = driver.findElement(By.xpath("//input[@name=\"firstname\"]"));
            username.sendKeys("Saurav");

            WebElement password = driver.findElement(By.xpath("//input[@name=\"lastname\"]"));
            password.sendKeys("Bhandare");

            WebElement radio_button = driver.findElement(By.xpath("//input[@id=\"sex-1\"]"));
            radio_button.click();

            WebElement radio_button2 = driver.findElement(By.xpath("//input[@id=\"exp-3\"]"));
            radio_button2.click();

            WebElement date = driver.findElement(By.xpath("//input[@id=\"datepicker\"]"));
            date.sendKeys("31-10-2000");

            WebElement checkbox = driver.findElement(By.xpath("//input[@id=\"profession-1\"]"));
            checkbox.click();

            WebElement dropdown_list = driver.findElement(By.xpath("//select[@class=\"input-xlarge\"]"));
            Select dropdown = new Select(dropdown_list);
            dropdown.selectByIndex(2);

            WebElement button = driver.findElement(By.xpath("//button[@id=\"submit\"]"));
            button.click();
    }

    @AfterTest
    public void close(){
        driver.close();
    }

}
