package Packone;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Assignment_132 {
	
	WebDriver  driver ;
	
	@Test(priority = 1 , invocationCount = 2)
	
	
	public void GoogleSearch1()
	
	{
		
		driver = new ChromeDriver() ;
		driver.get("https://google.com");
		
	WebElement searchfield = 	driver.findElement(By.name("q")) ;
	
	searchfield.sendKeys("Chennai") ;
		
	}
	
	
	@Test(priority = 2)
	
	public void GoogleSearch2()
	
	{
		driver = new ChromeDriver() ;
		driver.get("https://google.com");
		
	WebElement searchfield = 	driver.findElement(By.name("q")) ;
	
	searchfield.sendKeys("Kerala") ;
		
		
	}
	
	@Test(priority = 3 , timeOut = 500)
	
public void GoogleSearch3()
	
	{
		driver = new ChromeDriver() ;
		driver.get("https://google.com");
		
	WebElement searchfield = 	driver.findElement(By.name("q")) ;
	
	searchfield.sendKeys("Bangalore") ;
		
		
	}
	
	
	
	@Test(priority = 4 , enabled = true)
	
public void GoogleSearch4()
	
	{
		driver = new ChromeDriver() ;
		driver.get("https://google.com");
		
	WebElement searchfield = 	driver.findElement(By.name("q")) ;
	
	searchfield.sendKeys("Sheeradi") ;
		
		
	}
	
	
	
	
	@Test(priority = 5 , enabled = false)
	
public void GoogleSearch5()
	
	{
		driver = new ChromeDriver() ;
		driver.get("https://google.com");
		
	WebElement searchfield = 	driver.findElement(By.name("q")) ;
	
	searchfield.sendKeys("Ayodhi") ;
		
		
	}
	
	

}
