package Packone;

import org.testng.annotations.Test;

import graphql.Assert;

public class SkipTestcase {
	
	
	@Test
	public static void login()
	
	{
		Assert.assertTrue(false);
	}
	
	
	@Test
	public static void performaction()
	
	{
		System.out.println("Someaction");
	}
	
	@Test(dependsOnMethods="login")
	public static void logout()
	
	{
		System.out.println("logout");
	}

}
