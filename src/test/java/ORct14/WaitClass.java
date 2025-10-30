package ORct14;

import java.awt.AWTException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WaitClass 
{
	static WebDriver driver;
	JavascriptExecutor js;
	public void setup() {
		driver = new ChromeDriver();
		driver.get("https://demo.guru99.com/test/newtours/");
		//driver.manage().window().maximize();
		driver.manage().window().maximize();
		
		//JavascriptExecutor js = (JavascriptExecutor) driver;
		//js.executeScript("scroll(0,+400)");
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
	}
	public void login() throws AWTException
	{
		try
		{
			WebElement unm = driver.findElement(By.name("userName"));
			unm.sendKeys("mercury");
		}
		catch(NoSuchElementException e)
		{
			e.printStackTrace();
		}
		
		try
		{
			WebElement pwd = driver.findElement(By.name("password"));
			pwd.sendKeys("Venus");
		}
		catch(NoSuchElementException e)
		{
			e.printStackTrace();
		}
		
		try
		{
			WebElement submit = driver.findElement(By.name("submit"));
			submit.click();
		}
		catch(NoSuchElementException e)
		{
			e.printStackTrace();
		}
		
	}
	public static void main(String[] args) throws AWTException
	{
		WaitClass wc = new WaitClass();
		wc.setup();
		wc.login();
	}
}
