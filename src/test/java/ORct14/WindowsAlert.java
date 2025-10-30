package ORct14;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowsAlert {
	static WebDriver driver;

	public void setup() {
		driver = new ChromeDriver();
		driver.get("https://www.naukri.com/");
		driver.manage().window().maximize();
	}
	public void upload() throws AWTException {
		Robot robot=new Robot();
		driver.findElement(By.xpath("//a[@id='register_Layer']")).click();
		driver.findElement(By.xpath("//h2[text()='I'm experienced']")).click();
		driver.findElement(By.xpath("//div[@class='resume_upload']//button")).click();
		
		//save the upload file location
		StringSelection s=new StringSelection("C:\\Users\\sreens\\Downloads\\DSA Practice 1 2 1.pdf");
		
		//save the file in system memory
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s, null);
		
		//paste the file to the window alert textfield
		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_CONTROL);
		robot.keyRelease(KeyEvent.VK_V);
		
		//move to "open" option on alert
		robot.keyPress(KeyEvent.VK_TAB);
		robot.keyPress(KeyEvent.VK_TAB);
		robot.keyRelease(KeyEvent.VK_TAB);
		
		//to click upload file
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);	
	}
	public static void main(String[] args) throws AWTException {
		WindowsAlert alert=new WindowsAlert();
		alert.setup();
		alert.upload();
	}
}
