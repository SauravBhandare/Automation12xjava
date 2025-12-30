package org.example.Project5WebTables;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.util.List;

public class Awesomeqa_webtable {

    WebDriver driver = new ChromeDriver();

    @BeforeTest
    public void before_test(){
        driver.get("https://awesomeqa.com/webtable.html");
        driver.manage().window().maximize();
    }

    @Test
    public void functionality_test(){
      int row = driver.findElements(By.xpath("//table[@id=\"customers\"]/tbody/tr")).size();
        System.out.println(row);

        int col = driver.findElements(By.xpath("//table[@id=\"customers\"]/tbody/tr[2]/td")).size();
        System.out.println(col);


    }
}
