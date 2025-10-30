package ORct14;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class jQueryui 
{
	static WebDriver driver;
	public void setup()
	{
		driver = new ChromeDriver();
		driver.get("https://demo.guru99.com/test/newtours/");
		driver.manage().window().maximize();
	}
	public void getLinks()
	{
		driver.findElement(By.partialLinkText("Flight")).click();
	}
	public void getDepart() throws InterruptedException
	{
		WebElement dept = driver.findElement(By.xpath("//select[@name = 'fromPort']"));
		Select slct = new Select(dept);
		/*slct.selectByIndex(3);
		Thread.sleep(1000);
		slct.selectByValue("Acapulco");
		Thread.sleep(1000);
		slct.selectByVisibleText("Paris");*/
		
		List<WebElement> allopt = slct.getOptions();
		System.out.println(allopt.size());
		for(int i=0;i<allopt.size();i++)
		{
			if((allopt.get(i).getText()).equals("Paris"))
			{
				System.out.println(allopt.get(i).getText());
				allopt.get(i).click();
				break;
				
			}
			//Thread.sleep(500);
		}
	}
	public static void main(String[] args) throws InterruptedException
	{
		jQueryui jq = new jQueryui();
		jq.setup();
		jq.getLinks();
		jq.getDepart();
		driver.close();
	}
	
}
