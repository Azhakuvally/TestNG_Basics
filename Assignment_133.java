package Packone;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Assignment_133 {

	
	@BeforeSuite
	
	public static void BS()
	
	{
		System.out.println("BS");
	}
	
	@BeforeTest
	
	
public static void BT()
	
	{
		System.out.println("BT");
	}
	
	
	
	@BeforeClass
	
	
public static void BC()
	
	{
		System.out.println("BC");
	}
	
	
	@BeforeMethod
	
	
public static void BM()
	
	{
		System.out.println("BM");
	}
	
	
	@Test
	
	
public static void Method1()
	
	{
		System.out.println("Method1Test");
	}
	
	
	
	@AfterMethod
	
	
	
	public static void AM()
	
	{
		
		
			System.out.println("AfterMethod");
		
		
	}
	
	
	@AfterClass
	
	
	public static void AC()
	
	{
		
		
			System.out.println("AfterClass");
		
		
	}
	
	
 @AfterTest
	
	
	public static void AT()
	
	{
		
		
			System.out.println("AfterTest");
		
		
	}
 
 @AfterSuite
	
	
	public static void AS()
	
	{
		
		
			System.out.println("AfterSuite");
		
		
	}
	
	
}
