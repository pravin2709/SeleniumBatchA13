package AssertionMethods;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class MyntraAssert {
	@Test
	public void HardAssertion() throws InterruptedException {
		String expected_url = "https://www.myntra.com/";
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.myntra.com/");
		assertEquals(driver.getCurrentUrl(),expected_url,"I am not in my targetd page");
		System.out.println("I am in my targetd page");
		
		Actions act = new Actions(driver);
		WebElement men = driver.findElement(By.xpath("//a[@data-group='men']"));
		act.moveToElement(men).perform();
		Thread.sleep(2000);
		
		 WebElement jackets = driver.findElement(By.xpath("//a[text()='Jackets' and @data-reactid='41']"));
		 assertTrue(jackets.isDisplayed(),"jackets is not visible");
		 System.out.println("jackets is visible");
		 act.click(jackets).perform();
		 
		 
		
	}
}
