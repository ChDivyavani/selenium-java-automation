package com.automation.practice;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TestNGBasics {
	
	@BeforeClass
	public void beforeClass()
	{
		System.out.println("Before Class");
	}
	
	@BeforeMethod
	public void setup()
	{
		System.out.println("Before");
	}
	
	@Test
	public void testOne()
	{
		System.out.println("Test1");
	}	
	
	@Test
	public void testTwo()
	{
		System.out.println("Test2");
	}
	
	@AfterMethod
	public void tearDown()
	{
		System.out.println("After");
	}
	
	@AfterClass
	public void afterClass()
	{
		System.out.println("After Class");
	}

}
