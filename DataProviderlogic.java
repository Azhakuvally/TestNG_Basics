package Packone;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderlogic {
	
	@DataProvider()
	
	public Object[] [] searchinput()
	
	{
		
		Object [] [] data = new Object [5] [1] ;
		
		data[0][0] = "Shoes" ;
		
		data[1][0] = "LipStick" ;
		
		data[2][0] ="LadiesJeans" ;
		
		data[3][0] = "MakeupKit";
		
		data[4][0] = "HandBags" ;
			
		
		return data;
		
		
		
	}
	
	
	
	@Test(dataProvider ="searchinput")
	
	public void Flipkartsearch(String input) 
	
	
	{
		
		EdgeDriver driver = new EdgeDriver() ;
		
		driver.get("https://www.flipkart.com/");
		
		driver.manage().window().maximize() ;
		
		driver.navigate().refresh() ;
		
		WebElement e1= driver.findElement(By.xpath("//input[@name='q']")) ;
		
		e1.sendKeys(input+Keys.ENTER) ;
		
		driver.quit() ;
		
		
		
	}
	
	
	

}
