package Oct17;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderDemo 
{
	WebDriver driver;
	@Test(dataProvider="dp")
	public void f(Integer n, String s)
	{
		System.out.println(n+" "+s);
	}
	
	@Test(dataProvider="dp")
	public void f2(Integer n, String s)
	{
		System.out.println(s);
	}
	
	@Test(dataProvider="dp")
	public void f3(Integer n, String s)
	{
		System.out.println(s);
	}
	@Test(dataProvider = "loginData")
    public void f4(String username, String password) {
        driver = new ChromeDriver();
        driver.get("https://demo.guru99.com/test/newtours/");

        WebElement unm = driver.findElement(By.name("userName"));
        unm.sendKeys(username);

        WebElement pwd = driver.findElement(By.name("password"));
        pwd.sendKeys(password);

        driver.findElement(By.name("submit")).click(); // Click login button

        driver.quit(); // Close browser after each test
    }

    @DataProvider
    public Object[][] loginData() {
        return new Object[][] {
            {"mercury", "mercury"},
            {"admin", "admin123"},
            {"testuser", "testpass"}
        };
    }

	
	public int add()
	{
		return 0;
	}

}
