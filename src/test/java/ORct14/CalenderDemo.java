package ORct14;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.JavascriptExecutor;

public class CalenderDemo 
{
	static WebDriver driver;
	public void setup() throws InterruptedException
	{
		driver = new ChromeDriver();
		driver.get("https://ksrtc.in/");
		//driver.manage().window().maximize();
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("scroll(0,+400)");
		Thread.sleep(2000);
	}
	public void booking()
	{
		driver.findElement(By.xpath("//input[@id='departDate']")).click();
	}
	public void datee()
	{
		driver.findElement(By.xpath("//div[@id='ui-datepicker-div']/div/table/tbody/tr[4]/td[2]/a[text()=\"20\"]")).click();
	}
	public void alldates() throws InterruptedException
	{
		//driver.findElement(By.xpath("//input[@id='departDate']")).click();
		List<WebElement> alldts = driver.findElements(By.xpath("//div[@id='ui-datepicker-div']/div/table/tbody/tr/td/a"));
		for(int i=0;i<alldts.size();i++)
		{
			List<WebElement> all = driver.findElements(By.xpath("//div[@id='ui-datepicker-div']/div/table/tbody/tr/td/a"));
			System.out.println(all.get(i).getText());
			Thread.sleep(1000);
			
			all.get(i).click();
			driver.findElement(By.xpath("//input[@id='departDate']")).click();
		}
	}
	public static void main(String[] args) throws InterruptedException
	{
		CalenderDemo cd = new CalenderDemo();
		cd.setup();
		
		cd.booking();
		//cd.datee();
		cd.alldates();
	}
}
