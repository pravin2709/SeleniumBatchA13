package AssertionMethods;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import java.time.Duration;
import org.openqa.selenium.WebDriver;

public class SoftAssertion {
	@Test
	public void orangeSoft() {
	   String expected_url = "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
	   WebDriver driver = new ChromeDriver();
	   driver.manage().window().maximize();
	   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	   driver.get("https://opensource-demo.orangehrmlive.com/");
	   
	   SoftAssert soft = new SoftAssert();
	   soft.assertEquals(driver.getCurrentUrl(), expected_url,"I am not in targeted webpage");
	   System.out.println("I am in my targeted page.");
	
}
	}
	
	
	
	


