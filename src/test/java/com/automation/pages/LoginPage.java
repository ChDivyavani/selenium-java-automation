package com.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage 
{
	private WebDriver driver;
	
	//declaring variables
	private By usernameField=By.id("user-name");
	private By passwordField=By.id("password");
	private By loginButton=By.id("login-button");
	private By errorMessage=By.cssSelector("[data-test='error']");
	
	
	public LoginPage(WebDriver driver) 
	{
        this.driver = driver;
    }
	
	public void login(String user, String pass)
	{
		WebElement username=driver.findElement(usernameField);
		username.clear();
		username.sendKeys(user);
		
		WebElement password=driver.findElement(passwordField);
		password.clear();
		password.sendKeys(pass);
		
		driver.findElement(loginButton).click();
	
	}
	
	public String getErrorMessage()
	{
		WebElement actualError=driver.findElement(errorMessage);
    	String actualErrorMsg=actualError.getText();
    	return actualErrorMsg;
	}

}
