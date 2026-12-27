package handson;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CSS_and_XPath_Locators {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		
		/*
		//CSS Selectors - Basics
		driver.get("https://testkru.com/Elements/TextFields");
		WebElement value = driver.findElement(By.cssSelector("input#preFilledTextField"));
		System.out.println("Pre-filled value: "+value.getAttribute("value"));
		WebElement disabled = driver.findElement(By.cssSelector("input[#disabledField"));
		System.out.println("Disabled value: "+disabled.getAttribute("value"));
		driver.quit();
		*/
		
		
		/*
		//CSS Attribute Selectors
		driver.get("https://testkru.com/Elements/TextFields");
		WebElement lastname=driver.findElement(By.cssSelector("input[placeholder='Enter your last name...']"));
		System.out.println("Found by placeholder: "+lastname.getAttribute("id"));
		WebElement pre=driver.findElement(By.cssSelector("input[name^=pre]"));
		System.out.println("Found by name prefix: "+pre.getAttribute("value"));
		driver.quit();
		*/
		
		
		/*
		//XPath Basics
		driver.get("https://testkru.com/Elements/Buttons");
		WebElement butt=driver.findElement(By.xpath("//button[@id='leftClick']"));
		System.out.println("Button 1: "+butt.getText());
		WebElement dis=driver.findElement(By.xpath("//button[@name='disabledButton']"));
		System.out.println("Button 2: "+dis.getText());
		driver.quit();
		*/
		
		
		/*
		//XPath Functions
		driver.get("https://testkru.com/Elements/Links");
		WebElement text1=driver.findElement(By.xpath("//a[contains(text(),'TextFields')]"));
		System.out.println("Contains 'TextFields': "+text1.getText());
		WebElement text2=driver.findElement(By.xpath("//a[starts-with(@id,'cypress')]"));
		System.out.println("Starts with 'cypress': "+text2.getText());
		*/
		
		
		
		
		//

	}

}
