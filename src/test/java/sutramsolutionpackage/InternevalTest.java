package sutramsolutionpackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class InternevalTest {
	
	WebDriver driver;
	
	@BeforeMethod
	public void setup() {
		
	System.setProperty("webdriver.chrome.driver", "C:\\Users\\91978\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
	driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://sutramsolutions.com/fake-data/Test/intern-eval.html");
	}
 
	@Test
	public void testvalidateNameandEmail() {
		driver.findElement(By.name("name")).sendKeys("Ravneet kaur");
		driver.findElement(By.name("email")).sendKeys("rrvit.ravu@gmail.com");
		driver.findElement(By.xpath("//button[text()='Register']")).click();
		
		System.out.println("Tested with valid name and email.");
	}

	@Test
	
	public void testInvalidNameandinvalidemail() {
		driver.findElement(By.name("name")).sendKeys("1234");
		driver.findElement(By.name("email")).sendKeys("fghshs");
		driver.findElement(By.xpath("//button[text()='Register']")).click();
		
		System.out.println("Tested with invalid name and email.");
	}
		
	@AfterMethod
	
	public void teardown() {
		if (driver != null) {
			driver.quit();
		}
	}
	
}
