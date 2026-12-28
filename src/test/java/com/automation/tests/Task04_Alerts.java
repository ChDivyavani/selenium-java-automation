package com.automation.tests;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Task04_Alerts 
{
	private static final String ALERTS_URL="https://the-internet.herokuapp.com/javascript_alerts";
	
	private WebDriver driver;
	
	@BeforeMethod
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	
    @Test
    public void simpleAlertTest() 
    {
    	driver.get(ALERTS_URL);
    	driver.findElement(By.xpath("//button[text()='Click for JS Alert']")).click();
    	Alert alert =driver.switchTo().alert();
    	Assert.assertEquals(alert.getText(), "I am a JS Alert");
    	alert.accept();
    	String result = driver.findElement(By.id("result")).getText();
    	Assert.assertEquals(result, "You successfully clicked an alert");
    }
    
    @Test
    public void confirmAlertTest() 
    {
    	driver.get(ALERTS_URL);
    	driver.findElement(By.xpath("//button[text()='Click for JS Confirm']")).click();
    	Alert alert=driver.switchTo().alert();
    	alert.accept();
    	String result = driver.findElement(By.id("result")).getText();
    	Assert.assertEquals(result, "You clicked: Ok");
    }

    @Test
    public void promptAlertTest() 
    {
    	driver.get(ALERTS_URL);
    	driver.findElement(By.xpath("//button[text()='Click for JS Prompt']")).click();
    	Alert alert=driver.switchTo().alert();
    	alert.sendKeys("Claude");
    	alert.accept();
    	String result=driver.findElement(By.id("result")).getText();
    	Assert.assertEquals(result,"You entered: Claude");
    }
    
    @AfterMethod
    public void tearDown()
    {
    	driver.quit();
    }

}
