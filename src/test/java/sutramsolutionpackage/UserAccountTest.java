package sutramsolutionpackage;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class UserAccountTest {
	
WebDriver driver;
	
	@BeforeMethod
	public void setup() {
		
	System.setProperty("webdriver.chrome.driver", "C:\\Users\\91978\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
	driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://sutramsolutions.com/fake-data/Test/users.html");
	}
 @Test
 public void testUserlistIsloaded() {
	 
	 List<WebElement> users = driver.findElements(By.id("userList"));
	 Assert.assertTrue(users.size() > 0, "User list should be loaded");
 }
 
 @Test
 public void testRefreshButton() throws InterruptedException{
	 List<WebElement> beforeRefresh = driver.findElements(By.id("userList"));
		int countBefore = beforeRefresh.size();
		driver.findElement(By.xpath("//button[text()='Refresh']")).click();	
		try { Thread.sleep(2000); } catch (InterruptedException e) {}
		List<WebElement> afterRefresh = driver.findElements(By.id("userList"));
		int countAfter = afterRefresh.size();
		
		Assert.assertTrue( countAfter == countBefore, "Product count should remain same after refresh");
		//Assert.assertEquals(countBefore, countAfter, "Product count should remain same after refresh");
	   System.out.println("Refresh button verified. Product count: " + countAfter);
 }
 
 

}
