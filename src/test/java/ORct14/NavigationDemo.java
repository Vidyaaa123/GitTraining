package ORct14;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class NavigationDemo 
{
	static WebDriver driver;
	public void setup()
	{
		driver = new ChromeDriver();
		driver.get("https://www.google.com/?zx=1760426695604&no_sw_cr=1");
		driver.manage().window().maximize();
	}
	public void Search()
	{
		WebElement search = driver.findElement(By.xpath("//textarea[@id='APjFqb']"));
		//search.sendKeys("Java");
		//search.sendKeys(Keys.ENTER);
		search.sendKeys("Java",Keys.chord(Keys.CONTROL, Keys.getKeyFromUnicode('f')));
	}
	public static void main(String[] args) throws InterruptedException
	{
		NavigationDemo nd = new NavigationDemo();
		nd.setup();
		nd.Search();
		
		driver.navigate().back();
		driver.navigate().forward();
		driver.navigate().refresh();
		driver.navigate().to("https://ksrtc.in/");
		
		//driver.navigate().to(new String("https://ksrtc.in/"));
		
	}
}
