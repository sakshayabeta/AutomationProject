package projectPack;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeTest;

public class BaseClass {
	public static WebDriver driver;
	@BeforeTest
	public void launch() throws InterruptedException
	{
		System.out.println("Launching browser...");
		driver=new FirefoxDriver();
		driver.get("http://localhost/orangehrm/orangehrm-5.7/orangehrm-5.7/web/index.php/auth/login");
		driver.manage().window().maximize();
		Thread.sleep(5000);	
	}
	
	  @AfterSuite
	  public void close() {
	  System.out.println("Closing browser..."); 
	  driver.close(); 
	  }
	  


}
