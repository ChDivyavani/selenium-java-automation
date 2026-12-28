package com.automation.tests;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Task03_FormElements

{
	private static final String CHECKBOX_URL = "https://the-internet.herokuapp.com/checkboxes";
	private static final String DROPDOWN_URL = "https://the-internet.herokuapp.com/dropdown";
	private static final String RADIO_URL = "https://testautomationpractice.blogspot.com/";

	private WebDriver driver;

	@BeforeMethod
	public void setUp() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	}

	@Test
	public void checkboxTest() {
		driver.get(CHECKBOX_URL);
		List<WebElement> checkBoxes = driver.findElements(By.cssSelector("input[type='checkbox']"));
		WebElement firstCheckbox = checkBoxes.get(0);
		if (!firstCheckbox.isSelected()) {
			firstCheckbox.click();
		}
		Assert.assertTrue(firstCheckbox.isSelected());

	}

	@Test
	public void dropdownTest() {
		driver.get(DROPDOWN_URL);
		WebElement dropdownElement = driver.findElement(By.id("dropdown"));
		Select dropdown = new Select(dropdownElement);
		dropdown.selectByVisibleText("Option 2");

		String selected = dropdown.getFirstSelectedOption().getText();
		Assert.assertEquals(selected, "Option 2");
	}
	
	@Test
	public void radioButtonTest() 
	{
		driver.get(RADIO_URL);
		WebElement maleRadioButton = driver.findElement(By.id("male"));
		WebElement femaleRadioButton = driver.findElement(By.id("female"));
		maleRadioButton.click();
		Assert.assertTrue(maleRadioButton.isSelected(),"Male should be selected");
		femaleRadioButton.click();
		Assert.assertTrue(femaleRadioButton.isSelected(),"Female should be selected");
		Assert.assertFalse( maleRadioButton.isSelected(),"Male should not be selected");
		}

	@AfterMethod
	public void tearDown() {
		driver.quit();
	}

}
