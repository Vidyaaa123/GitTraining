package ORct14;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultipleWindows 
{
	static WebDriver driver;
	JavascriptExecutor js;
	public void setup() {
		driver = new ChromeDriver();
		driver.get("https://www.w3schools.com/");
		driver.manage().window().maximize();
		js = (JavascriptExecutor) driver;
	}
	public void finding()
	{
		String mainId = driver.getWindowHandle();
		driver.findElement(By.xpath("//div[@id='subtopnav']/a[text()='PYTHON']")).click();
		
		//js.executeScript("arguments[0].scrollIntoView(true)", 
				//driver.findElement(By.xpath("//div[@class='w3-example']/h3[text()='Example']")));
		
		driver.findElement(By.xpath("//a[normalize-space()='Try it Yourself »']")).click();
		//driver.findElement(By.xpath("//div[@class='w3-bar]/button[text()='Run ❯']")).click();
		
		Set<String> allwin = driver.getWindowHandles();
		System.out.println(allwin.size());
		for(String w:allwin)
		{
			if(w.matches(mainId))
			{
				driver.switchTo().window(w);
				System.out.println("Parent id : "+w);
			}
			else
			{
				driver.switchTo().window(w);
				driver.findElement(By.id("runbtn")).click();
			}
		}
	}
	public static void main(String[] args)
	{
		MultipleWindows mw = new MultipleWindows();
		mw.setup();
		mw.finding();
	}
}
