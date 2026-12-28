package com.automation.tests;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Practice01_Checkbox 
{

    private WebDriver driver;

    @BeforeMethod
    public void setUp()
    {
    	driver= new ChromeDriver();
    	driver.manage().window().maximize();
    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @Test
    public void checkboxTest() {
        driver.get("https://the-internet.herokuapp.com/checkboxes");
        List<WebElement> checkboxes = driver.findElements(By.cssSelector("input[type='checkbox']"));
        Assert.assertFalse(checkboxes.isEmpty(),"No checkboxes found, check the selector");
        WebElement firstCheckbox=checkboxes.get(0);
        if(!firstCheckbox.isSelected())
        {
        	firstCheckbox.click();
        }
        Assert.assertTrue(firstCheckbox.isSelected());
    }
    
    @AfterMethod
    public void tearDown()
    {
    	driver.quit();
    }

}