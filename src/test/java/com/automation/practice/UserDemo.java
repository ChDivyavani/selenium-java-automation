package com.automation.practice;

public class UserDemo {

	public static void main(String[] args) 
	{
		User user1 = new User("standard_user" , "secret_sauce");
		User user2 = new User("locked_out_user", "secret_sauce");
		
		user1.printDetails();
		user2.printDetails();
		

	}

}
