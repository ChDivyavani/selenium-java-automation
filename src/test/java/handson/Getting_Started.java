package handson;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Getting_Started {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		
		/*
		//First Selenium Script
		driver.get("https://testkru.com/Elements/TextFields");
		String pageTitle = driver.getTitle();
		System.out.println("Title: "+pageTitle);
		driver.quit();
		*/
		
		
		/*
		//Navigate between pages
		driver.get("https://testkru.com/Elements/TextFields");		
		System.out.println("Page 1: "+driver.getTitle());
		driver.navigate().to("https://testkru.com/Elements/Buttons");
		System.out.println("Page 2: "+driver.getTitle());
		driver.quit();
		*/
		
		
		
		//Browser Back and Forward Navigation
		driver.navigate().to("https://testkru.com/Elements/TextFields");
		driver.get("https://testkru.com/Elements/Buttons");
		driver.navigate().back();
		System.out.println("After back: "+driver.getTitle());
		driver.navigate().forward();
		System.out.println("After forward: "+driver.getTitle());
		driver.quit();
		
		
		
		

	}

}
