package Sample;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Demo 
{
	public static void main (String[] args)
	{
		System.out.println("HI");
		WebDriver driver = new ChromeDriver();
		/*WebDriver obj = new SafariDriver();
		driver.get("https://web-notification.capgemini.com/ca_block_std?url=https%3a%2f%2fwww%2efacebook%2ecom%2f&referer=https%3a%2f%2fwww%2egoogle%2ecom%2f&reason=Not+allowed+to+browse+Social+Networking+category&reasoncode=CATEGORY_DENIED&timebound=1&action=deny&kind=category&rule=1113511&cat=Social+Networking&user=vidyashree.c@capgemini.com&locid=00000000&lang=en_US&zsq=tTvHQspq0TZVrqPLT04p0JjvLHvSLVrs5v6VQMjzsq");
		
		System.setProperty("webdriver.edge.driver","C:\\Users\\vidyasc\\Downloads\\edgedriver_win64\\msedgedriver.exe");
		WebDriver driver = new EdgeDriver();
		driver.get("https://www.facebook.com/");
		
		System.setProperty("webdriver.geckodriver.driver","C:\\Users\\vidyasc\\Downloads\\geckodriver-v0.36.0-win-aarch64\\geckodriver.exe");
		WebDriver driver = new FirefoxDriver();*/
		driver.get("https://www.capgemini.com/");
		
		String url = driver.getCurrentUrl();
		System.out.println(url);
		
		String expectedUrl = "https://www.capgemini.com/";
		
		if(url.equals(expectedUrl))
		{
			System.out.println("URL matched");
		}
		else
		{
			System.out.println("Failed");
		}
		String title = driver.getTitle();
		System.out.println(title);
		
		
	}
}
