package ORct14;

import java.io.File;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScreenshotDemo 
{
	static WebDriver driver;
	public void setup()
	{
		driver = new ChromeDriver();
		driver.get("https://www.amazon.com/");
		driver.manage().window().maximize();
	}
	public void Screen1()
	{
		try
		{
			File x = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
			File y = new File("./src/test/java/ORct14/img.png");
			FileUtils.copyFile(x, y);
		}
		catch(IOException e)
		{
			e.printStackTrace();
		}
	}
	public void screen2()
	{
		try
		{
			Date date = new Date();
			DateFormat df = new SimpleDateFormat("yyyy-MM-dd hh-mm-ss");
			String time = df.format(date);
			
			File a = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
			File b = new File("./src/test/java/ORct14/"+time+".png");
			FileUtils.copyFile(a, b);
		}
		catch(IOException e)
		{
			e.printStackTrace();
		}
	}
	public static void main(String[] args) throws InterruptedException
	{
		ScreenshotDemo sd = new ScreenshotDemo();
		sd.setup();
		sd.Screen1();
		sd.screen2();
		
	}
}
