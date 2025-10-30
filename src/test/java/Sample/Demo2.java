package Sample;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demo2 
{
	static WebDriver driver;
	public static void setup()
	{
		driver = new ChromeDriver();
		driver.get("https://demo.guru99.com/test/newtours/");
		
	}
	public void login() throws InterruptedException
	{
		WebElement usernm = driver.findElement(By.name("userName"));
		usernm.sendKeys("Mercury");
		//driver.findElement(By.name("username")).sendKeys("Mars");
		
		WebElement pwd = driver.findElement(By.name("password"));
		pwd.sendKeys("Venus");
		Thread.sleep(1000);
		pwd.clear();
		pwd.sendKeys("Earth");
		
		WebElement btn = driver.findElement(By.name("submit"));
		btn.click();
	}
	
	public void getLinks()
	{
		//driver.findElement(By.linkText("REGISTER")).click();
		driver.findElement(By.partialLinkText("Flight")).click();
	}
	
	public void Xpath()
	{
		WebElement xP = driver.findElement(By.xpath("//input[@name='userName']"));
		xP.sendKeys("Varshini");
		
		
	}
	public void getImg()
	{
		WebElement gi = driver.findElement(By.xpath("//img[@alt='Featured Destination: Aruba']"));
	}
	public void tripType()
	{
		driver.findElement(By.xpath("//input[@value='oneway']")).click();
		
	}
	
	public static void main (String[] args) throws InterruptedException 
	{
		Demo2 obj = new Demo2();
		obj.setup();
		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getTitle());
		obj.login();
		obj.getLinks();
		//obj.Xpath();
		obj.tripType();
		
	}
	
}
