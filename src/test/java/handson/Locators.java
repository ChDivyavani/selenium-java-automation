package handson;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locators {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		
		/*
		//Find Element by ID
		driver.get("https://testkru.com/Elements/TextFields");
		WebElement lastnameField= driver.findElement(By.id("lastNameWithPlaceholder"));
		String placeholderAttribute = lastnameField.getAttribute("placeholder");
		System.out.println("Placeholder: "+placeholderAttribute);
		driver.quit();
		*/
		
		
		/*
		//Find Element by Name
		driver.get("https://testkru.com/Elements/TextFields");
		WebElement fieldFour= driver.findElement(By.name("uneditable"));
		String value= fieldFour.getAttribute("value");
		String tagName = fieldFour.getTagName();
		System.out.println("Value: "+value);
		System.out.println("Tag: "+tagName);
		driver.quit();
		*/
		
		
		/*
		//Find Element by Class Name
		driver.get("https://testkru.com/Elements/TextFields");
		WebElement id= driver.findElement(By.className("last-name-input"));
		System.out.println("Element ID: "+id.getAttribute("id"));
		driver.quit();
		*/
		
		
		/*
		//Find Element by Tag Name
		driver.get("https://testkru.com/Elements/TextFields");
		WebElement tag= driver.findElement(By.tagName("h2"));
		System.out.println("Heading: "+tag.getText());
		driver.quit();
		*/
		
		
		/*
		//Find Element by Link Text
		driver.get("https://testkru.com/Elements/Links");
		WebElement link=driver.findElement(By.linkText("Go to Homepage"));
		System.out.println("Link 1 ID: "+link.getAttribute("id"));
		WebElement text=driver.findElement(By.linkText("Visit Google Website"));
		System.out.println("Link 2 ID: "+text.getAttribute("id"));
		driver.quit();
		*/
		
		
		/*
		//Find Element by Partial Link Text
		driver.get("https://testkru.com/Elements/Links");
		WebElement link1=driver.findElement(By.partialLinkText("TextFields"));
		System.out.println("Link 1: "+link1.getText());
		
		List<WebElement> button = driver.findElements(By.partialLinkText("Buttons"));
		//for(WebElement btn:button)
		//{
			//System.out.println(btn.getText());
		//}
		System.out.println("Link 2: "+button.get(2).getText());
		//WebElement link2=driver.findElement(By.partialLinkText("Buttons"));
		//System.out.println("Link 2: "+link2.getText());
		driver.quit();
		*/
		
		
		
		/*
		//Find Multiple Elements with findElements()
		driver.get("https://testkru.com/Elements/RadioButtons");
		List<WebElement> radio = driver.findElements(By.tagName("input"));
		System.out.println("Total radio buttons: "+radio.size());
		System.out.println("First radio ID: "+radio.get(0).getAttribute("id"));
		driver.quit();
		*/
		
		

	}

}
