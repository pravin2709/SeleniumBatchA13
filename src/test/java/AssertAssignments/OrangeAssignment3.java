package AssertAssignments;

import static org.testng.Assert.assertEquals;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class OrangeAssignment3 {
	@Test
	public void oranngeHRM() throws InterruptedException
	{   String expected_url="https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
		String expected_username="Admin";
		String expected_password="admin123";
        String expected_login="https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index";
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://opensource-demo.orangehrmlive.com/");
		assertEquals(driver.getCurrentUrl(), expected_url,"Both the url are not same");
		System.out.println("I am in My targeted page.");
		
		 WebElement username = driver.findElement(By.xpath("//input[@name='username']"));
		 username.sendKeys("Admin");
		 assertEquals(username.getAttribute("value"), expected_username,"username is wrong");
		 System.out.println("username is correct");
		 
		
         WebElement password = driver.findElement(By.xpath("//input[@name='password']"));
		 password.sendKeys("admin123");
		 assertEquals(password.getAttribute("value"), expected_password,"Password is wrong ");
		 System.out.println("password is correct");
		  
		 WebElement login = driver.findElement(By.xpath(" //button[@type='submit']"));
		 login.click();
		 assertEquals(driver.getCurrentUrl(), expected_login,"home page is not open");
		 System.out.println("login is successfull and home page is open");
		 
		 WebElement admin = driver.findElement(By.xpath("//a[@class='oxd-main-menu-item active']"));
		 admin.click();
		 String expected_admin="https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index";
		 assertEquals(driver.getCurrentUrl(), expected_admin);
		 
		  Thread.sleep(3000);
		  driver.quit();
      
	}
}
