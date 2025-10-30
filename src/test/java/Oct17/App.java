package Oct17;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;


import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class App 
{
	WebDriver driver;
	Screenshot1 sc1;
	@Parameters({"browser"})
	
	@BeforeClass
	public WebDriver launch(String browser)
	{
		switch(browser)
		{
			case "chrome" : driver = new ChromeDriver();
							break;
			case "firefox" : driver = new FirefoxDriver();
							 break; 
			case "safari" : driver = new SafariDriver();
							break;
			case "edge" :   
				System.setProperty("webdriver.edge.driver", "C:\\Users\\vidyasc\\Downloads\\edgedriver_win64 (1)\\msedgedriver.exe");
							driver = new EdgeDriver();
							break;
			default : System.out.println("Invalid Browser found.");
		
		}
		//driver.get(url);
		sc1=new Screenshot1();
		return driver;
	}
	
	@Parameters({"Url"})
	@Test
	public void loginTc(String Url)
	{
		driver.get(Url);
		Assert.assertEquals("aaa","bbb");
		//Assert
	}
	
	
//	@Test
//	public void search(String url2)
//	{
//		driver.get(url2);
//	}
	
	@AfterMethod
	public void tearDown(ITestResult res)
	{
		//screenshot
		int actualStatus=res.getStatus();
		int expectStatus = ITestResult .FAILURE;
		
		if(actualStatus==expectStatus)
		{
			
			sc1.Screen1(driver);
		}
	}
}
