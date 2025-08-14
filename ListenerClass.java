package Packone;





import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

public class ListenerClass implements ITestListener


{



	@Override
	public void onTestSuccess (ITestResult result)
	
	{
		// TODO Auto-generated method stub
		ITestListener.super.onTestSuccess(result);
		
		Reporter.log("Amazon Login functionality is working");
		
		
		
		TakesScreenshot ts = Assignment133.driver ;
		
	File srcfile =	ts.getScreenshotAs(OutputType.FILE) ;
	
	
	TakesScreenshot ts1 = ProceedtoCheckout_Amazon.driver ;
	
File srcfile1 =	ts1.getScreenshotAs(OutputType.FILE) ;
	
	File Dest = new File ("C:\\Users\\chock\\eclipse-workspace\\TestNGCodes\\src\\Packone\\ScreenshotsofPassedTestcases\\"+Math.random()+".png");
	
	
		try {
			FileHandler.copy(srcfile, Dest) ;
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		try {
			FileHandler.copy(srcfile1, Dest);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	
	
		
	}

	@Override
	public void onTestFailure(ITestResult result)
	
	
	{
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailure(result);
		
		Reporter.log("Amazon Login functionality is not working");
		
		TakesScreenshot ts = Assignment133.driver ;
		
		File srcfile =	ts.getScreenshotAs(OutputType.FILE) ;
		
		File Dest = new File ("C:\\Users\\chock\\eclipse-workspace\\TestNGCodes\\src\\Packone\\ScreenshotsofFailedTestcases\\"+Math.random()+".png");
		
		
		
		TakesScreenshot ts1 = ProceedtoCheckout_Amazon.driver ;
		
		File srcfile1 =	ts1.getScreenshotAs(OutputType.FILE) ;
		
			try {
				FileHandler.copy(srcfile, Dest);
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			
		try {
			FileHandler.copy(srcfile1, Dest);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
			
			
		
	}

	
	
	

}
