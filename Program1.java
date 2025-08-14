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

public class Program1 {
	
	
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
	
	
	@AfterSuite
	
	public static void AS()
	
	{
		
		System.out.println("AS");
	}
	
	@AfterTest
	
	
public static void AT()
	
	{
		
		System.out.println("AT");
	}
	
	
	@AfterClass
	
	
public static void AC()
	
	{
		
		System.out.println("AC");
	}
	
	
	@AfterMethod
	
	
public static void AM()
	
	{
		
		System.out.println("AM");
	}
	
	
	
	@Test
	
	public static void anu()
	{
		
		
		
		System.out.println("Anu");
	
		
		
	}
	
	
	@Test
	
	
	public static void quit ()
	
	{
		
		
		System.out.println("quit");
		
		
		
		
	}
	
	
	@Test
	
	
	void login()
	
	{
		System.out.println("login");
	}
	
	@Test
	
	
	void logout()
	
	{
		System.out.println("logout");
	}
	
	
	@Test
	
	
	void Registration()
	
	{
		System.out.println("Registration");
	}

}
