package org.example.Locators;

import org.checkerframework.checker.units.qual.C;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Link_Text_Login {
    @Test
    public void check_link_text() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://app.vwo.com/");
        driver.manage().window().maximize();
        Thread.sleep(2000);


       // WebElement find_link_text = driver.findElement(By.linkText("Start a free trial"));
        // find_link_text.click();

        WebElement find_partial_link_text = driver.findElement(By.partialLinkText("free trial"));
        find_partial_link_text.click();


        WebElement enter_email_id = driver.findElement(By.id("page-v1-step1-email"));
        enter_email_id.sendKeys("saurav.bhandare@avenuess.info");
        Thread.sleep(1000);

        WebElement select_checkbox = driver.findElement(By.name("gdpr_consent_checkbox"));
        select_checkbox.click();
        Thread.sleep(1000);

        WebElement click_button = driver.findElement(By.xpath("/html/body/div[1]/div/div/div[2]/div[1]/div/div[2]/div[1]/form/div[3]/button"));
        click_button.click();
        Thread.sleep(3000);

        WebElement check_validation = driver.findElement(By.xpath("/html/body/div[1]/div/div/div[2]/div[1]/div/div[2]/div[1]/form/div[1]/div"));

        Assert.assertEquals(check_validation.getText(),"The email address you entered is incorrect.");
        Thread.sleep(1000);

        driver.close();

    }
}
