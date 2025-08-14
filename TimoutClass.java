package Packone;

import org.testng.annotations.Test;

public class TimoutClass {
	
	
	@Test(timeOut = 1000 , retryAnalyzer = RetryLogic.class)
	
	public void Printnumber() throws InterruptedException
	
	{
		Thread.sleep(2000);
		
		for(int i = 0 ; i <25000 ;i++)
			
		{
			
			System.out.println(i);
			
		}
	}

}
