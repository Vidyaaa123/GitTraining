package Oct17;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class Screenshot1 
{WebDriver driver;
	public void Screen1(WebDriver driver)
	{
		try
		{
			this.driver=driver;
			File x = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
			File y = new File("./src/test/java/Oct17/sc2.png");
			FileUtils.copyFile(x, y);
		}
		catch(IOException e)
		{
			e.printStackTrace();
		}
	}
}
