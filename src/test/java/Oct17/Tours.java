package Oct17;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Tours {
	WebDriver driver;
	
	@BeforeTest
	
	
	  //@BeforeClass
	  @BeforeMethod
	  public void setup()
	  {
	  	driver = new ChromeDriver();
	  	driver.get("https://demo.guru99.com/test/newtours/");
	  }
  @Test(priority=1)
  public void loginTc() 
  {
	  	
		
		Assert.assertEquals(driver.getTitle(), "Welcome: Mercury Tours");
		
		WebElement unm = driver.findElement(By.name("userName"));
		unm.sendKeys("mercury");
	
		WebElement pwd = driver.findElement(By.name("password"));
		pwd.sendKeys("mercury");
	
		WebElement submit = driver.findElement(By.name("submit"));
		submit.click();
		
		WebElement ref = driver.findElement(By.xpath("//h3[normalize-space()='Login Successfully']"));
		System.out.println(ref.getText());
		Assert.assertEquals(ref.getText(), "Login Successfully");
  }
  @Test(priority=2, dependsOnMethods = {"loginTc"})
  public void verifySignOn()
  {
	  WebElement signOf = driver.findElement(By.linkText("SIGN-OFF"));
	  boolean status = signOf.isDisplayed();
	  Assert.assertTrue(status);
  }
  //@AfterClass
  @AfterMethod
  public void tearDown()
  {
	  driver.close();
  }
}
