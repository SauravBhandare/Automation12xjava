package org.example.Project2HRLogin;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class katalon_LoginPage {

    @Test
    public void Katalon_appointment_page() throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.get("https://katalon-demo-cura.herokuapp.com/");
        driver.manage().window().maximize();
        Thread.sleep(1000);

        WebElement Get_appointment = driver.findElement(By.xpath("//a[@id=\"btn-make-appointment\"]"));
        Get_appointment.click();
        Thread.sleep(1000);

        WebElement username = driver.findElement(By.xpath("//input[@name=\"username\"]"));
        username.sendKeys("John Doe");
        Thread.sleep(1000);

        WebElement password = driver.findElement(By.xpath("//input[@name=\"password\"]"));
        password.sendKeys("ThisIsNotAPassword");
        Thread.sleep(1000);

        WebElement Submit_button = driver.findElement(By.xpath("//button[@id=\"btn-login\"]"));
        Submit_button.click();
        Thread.sleep(1000);

        


    }
}
