package Packone;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class Assignment_134 extends BaseClass_Assignment_134


{
	
	
	@Test
	
	public void googlesearch()
	
	{
		driver.get("https://www.google.com/");
		WebElement searchfield= driver.findElement(By.name("q")) ;
		
		searchfield.sendKeys("India"+Keys.ENTER);
		
	}

}
