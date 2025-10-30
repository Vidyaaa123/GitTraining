package ORct14;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RadioDemo 
{
	static WebDriver driver;
	public void setup()
	{
		driver = new ChromeDriver();
		driver.get("https://ksrtc.in/");
	}
	public void verifyOneWay()
	{
		driver.findElement(By.xpath("//label/span[text()='One Way']")).click();
		//label/span[contains(text(), 'One Way')]
	}
	public void checkBox()
	{
		driver.findElement(By.xpath("//input[@type='checkbox']")).click();
	}
	public void verifyRoundTrip()
	{
		driver.findElement(By.xpath("//label/span[text()='Round Trip']")).click();
		//label/span[contains(text(), 'Round Trip')]
	}
	public void verifyallTrip() throws InterruptedException
	{
		// //input[@class='mode_radio']
		// //div[@class='mode--wrap']//label/span
		List<WebElement> allradio = driver.findElements(By.xpath("//div[@class='mode--wrap']//label/span"));
		/*for(int i=0;i<allradio.size();i++)
		{
			System.out.println(allradio.get(i).getText());
			allradio.get(i).click();
			Thread.sleep(1000);
		}*/
		
		for(WebElement e : allradio)
		{
			System.out.println(e.isDisplayed());
			System.out.println(e.isEnabled());
			System.out.println(e.isSelected());
			System.out.println(e.getText());
			if(!e.isSelected())
				e.click();
		}
	}
	public static void main(String[] args) throws InterruptedException
	{
		RadioDemo radio = new RadioDemo();
		radio.setup();
		//radio.checkBox();
		//radio.verifyRoundTrip();
		//Thread.sleep(2000);
		//radio.verifyOneWay();
		radio.verifyallTrip();
	}
}
