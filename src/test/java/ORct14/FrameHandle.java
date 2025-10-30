package ORct14;


import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;


public class FrameHandle 
{
	static WebDriver driver;
	JavascriptExecutor js;
	Actions action;
	public void setup() {
		driver = new ChromeDriver();
		driver.get("https://jqueryui.com/droppable/");
		driver.manage().window().maximize();
		js = (JavascriptExecutor) driver;
		action = new Actions(driver);
	}
	public void handleFrame()
	{
		WebElement frameEle = driver.findElement(By.xpath("//iframe[@class='demo-frame']"));
		driver.switchTo().frame(frameEle);
		
		WebElement ele1 = driver.findElement(By.id("draggable"));
		WebElement ele2 = driver.findElement(By.id("droppable"));
		
		int x=ele2.getLocation().getX();//co-ordinates of x axis
		int y=ele2.getLocation().getY();//co ordinate of y axis
		
		//action.dragAndDrop(ele1, ele2).perform();
		action.dragAndDropBy(ele1, 148, 10).perform();
		
		String txt = ele2.getText();
		if(txt.matches("Dropped!"))
		{
	System.out.println("Successfully dropped...");
		}
		else
		{
			System.out.println("Failed");
		}
	}
	public static void main(String[] args)
	{
		FrameHandle fm =new FrameHandle();
		fm.setup();
		fm.handleFrame();
	}
}
