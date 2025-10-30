package ORct14;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertDemo 
{
	static WebDriver driver;
	public void setup() 
	{
		driver = new ChromeDriver();
		driver.get("https://ksrtc.in/");
		driver.manage().window().maximize();
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("scroll(0,+400)");
		//Thread.sleep(2000);
		driver.findElement(By.xpath("//div[@id='corover-close-btn']")).click();
	}
	public void fill()
	{
		driver.findElement(By.xpath("//span[normalize-space()='Select Departure City']")).click();
		//List<WebElement> city = 
	}
	public void searchBuses()
	{
		driver.findElement(By.xpath("//div[@id='submitSearch']")).click();
		String txt = driver.switchTo().alert().getText();
		System.out.println(txt);
		
		if(txt.matches("Please select start place."))
		{
			System.out.println("Valid alert...");
			driver.switchTo().alert().accept();
			
		}
		else
		{
			System.out.println("Invalid alert...");
			driver.switchTo().alert().dismiss();
		}
		
	}
	public static void main(String[] args) 
	{
		AlertDemo alert = new AlertDemo();
		alert.setup();
		alert.searchBuses();
	}
}
 