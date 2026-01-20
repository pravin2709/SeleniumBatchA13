package AssertAssignments;

import static org.testng.Assert.assertEquals;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class OrangeHRM {
	@Test 
	public void hardAssert() throws InterruptedException {
		String expected_url = "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
		String Expected_login = "https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index";
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		assertEquals(driver.getCurrentUrl(),expected_url, "I am not in My Targeted Page");
		System.out.println("I am in My Targeted page.");
		
		Actions act = new Actions(driver);
		WebElement username = driver.findElement(By.xpath("//input[@placeholder='Username']"));
	    act.sendKeys(username, "Admin").perform();
	    WebElement password = driver.findElement(By.xpath("//input[@placeholder='Password']"));
	    act.sendKeys(password, "admin123").perform();
	    WebElement login = driver.findElement(By.xpath("//button[@type='submit']"));
	    act.click(login).perform();
//	    Thread.sleep(2000);
	    
	    assertEquals(driver.getCurrentUrl(), Expected_login,"User Login is not Successfully.");
	    System.out.println("User is Login Successfully.");
	    
	    driver.quit();
	    
	   
	}
	
	

}
