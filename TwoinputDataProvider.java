package Packone;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.ss.util.NumberToTextConverter;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.testng.Reporter;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class TwoinputDataProvider {
	
	//Data Provider and data driven testing 
	

	@DataProvider() 
	
	public Object[][] Credentials() throws EncryptedDocumentException, IOException, InterruptedException
	
	
	
	{
		FileInputStream F1 = new FileInputStream("C:\\Users\\chock\\Desktop\\Credentials.xlsx") ;
		
		
		Workbook wb =  WorkbookFactory.create(F1 ) ;
		
		
		Object[] [] ob = new Object [5][2] ;
		
		
		

			
			
			
		
			
		 ob [0][0] = NumberToTextConverter.toText(wb.getSheet("Logindetails").getRow(0).getCell(0).getNumericCellValue());
		 Thread.sleep(1000);
		 ob [0][1] = wb.getSheet("Logindetails").getRow(0).getCell(1).getStringCellValue() ;
			
		 ob [1][0] = NumberToTextConverter.toText(wb.getSheet("Logindetails").getRow(1).getCell(0).getNumericCellValue());
		 Thread.sleep(1000);
		 ob [1][1] = wb.getSheet("Logindetails").getRow(1).getCell(1).getStringCellValue() ;
		 
		 
		 ob [2][0] = NumberToTextConverter.toText(wb.getSheet("Logindetails").getRow(2).getCell(0).getNumericCellValue());
		 Thread.sleep(1000);
		 ob [2][1] = wb.getSheet("Logindetails").getRow(2).getCell(1).getStringCellValue() ;
		 
		 
		 ob [3][0] = NumberToTextConverter.toText(wb.getSheet("Logindetails").getRow(3).getCell(0).getNumericCellValue());
		 Thread.sleep(1000);
		 ob [3][1] = wb.getSheet("Logindetails").getRow(3).getCell(1).getStringCellValue() ;
		 
		 ob [4][0] = NumberToTextConverter.toText(wb.getSheet("Logindetails").getRow(4).getCell(0).getNumericCellValue());
		 Thread.sleep(1000);
		 ob [4][1] = wb.getSheet("Logindetails").getRow(4).getCell(1).getStringCellValue() ;
		 
		
			return ob;
			
			
		
		
	}
	
	
@Test(dataProvider = "Credentials")
	
	public void AmazonSignin(String username , String Password) throws InterruptedException, IOException
	
	
	{
	
		ChromeDriver driver = new ChromeDriver() ;
		
		Reporter.log("Launching the application");
		
		driver.get("https://www.amazon.in/");
		
		Thread.sleep(1000);
		
		driver.navigate().refresh() ;
		
		WebElement e1 = driver.findElement(By.xpath("//div[@id='nav-link-accountList']")) ;
		
		Actions a1 = new Actions(driver) ;
		a1.moveToElement(e1).perform() ;
		
		
		WebElement e2 = driver.findElement(By.xpath("//a[@class='nav-action-signin-button']/span[.='Sign in']")) ;
		
		e2.click() ;
		
		WebElement e3 = driver.findElement(By.id("ap_email_login")) ;
		
		
		e3.sendKeys(username) ;
		
		Reporter.log("Entering Username");
		
		 Reporter.log("UserName is --> "+username) ;
		
		Thread.sleep(2000);
		
		WebElement e4 = driver.findElement(By.className("a-button-input"));
		
		e4.click() ;
		
		Thread.sleep(4000) ;
		
         WebElement e5 = driver.findElement(By.id("ap_password")) ;
         
         Reporter.log("Entering Username");
		
		e5.sendKeys(Password) ;
		
		Reporter.log("Password is -> "+Password) ;
		
		
		
		Thread.sleep(2000) ;
        WebElement e6 = driver.findElement(By.id("auth-signin-button"));
		
		e6.click() ;
		
		Thread.sleep(3000) ;
		 
		 driver.quit() ;
		 
		 Thread.sleep(1000);
		 
		
		 
		
		
	}

		
		
		
		
		
		
		
		
		
	

}
