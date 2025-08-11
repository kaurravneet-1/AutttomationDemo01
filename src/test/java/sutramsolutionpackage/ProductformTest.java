package sutramsolutionpackage;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import dev.failsafe.internal.util.Assert;

public class ProductformTest {
	
WebDriver driver;
	
	@BeforeMethod
	public void setup() {
		
	System.setProperty("webdriver.chrome.driver", "C:\\Users\\91978\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
	driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://sutramsolutions.com/fake-data/Test/products.html");
	}
 
	@Test
	public void testProductInventoryTableisDisplayed() {
		
		WebElement table = driver.findElement(By.id("productTable"));
		Assert.isTrue(table.isDisplayed(), "Product Inventory table should be visible");
		//Assert.assertTrue(table.isDisplayed(), "Product Inventory table should be visible");
	}
	@Test
	public void testRefreshButtonupdatesInventory() {
		List<WebElement> beforeRefresh = driver.findElements(By.xpath("//table[@id='productTable']/tbody/tr"));
		int countBefore = beforeRefresh.size();
		driver.findElement(By.xpath("//button[text()='Refresh']")).click();	
		try { Thread.sleep(2000); } catch (InterruptedException e) {}
		List<WebElement> afterRefresh = driver.findElements(By.xpath("//table[@id='productTable']/tbody/tr"));
		int countAfter = afterRefresh.size();
		
		Assert.isTrue( countAfter == countBefore, "Product count should remain same after refresh");
		//Assert.assertEquals(countBefore, countAfter, "Product count should remain same after refresh");
	   System.out.println("Refresh button verified. Product count: " + countAfter);
	}

	
}
