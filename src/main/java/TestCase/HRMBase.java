package TestCase;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

public class HRMBase {
	public static WebDriver driver = null;
	public static String browser = "chrome";
	@BeforeClass
	public void precondition() {
		if (browser.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
		}else if (browser.equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();
		}else if (browser.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();
		}else if (browser.equalsIgnoreCase("safari")) {
			driver = new SafariDriver();
	
		}else if(browser.equalsIgnoreCase("internetexplorer")) {
			driver = new InternetExplorerDriver();
		}else {
			driver = new ChromeDriver();
		}
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	}
	@BeforeMethod
	public void login() {
		driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin");
		driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		System.out.println("User Login Successfull.🙏🏻");
	}
	@AfterMethod
	public void logout() {
		driver.findElement(By.xpath("//img[@class='oxd-userdropdown-img']")).click();
		driver.findElement(By.xpath("//a[contains(text(),\'Logout\')]")).click();
		System.out.println("Log out Successfull.👋🏻");
	}
	@AfterClass
	public void postcondition() throws InterruptedException {
		Thread.sleep(2000);
		driver.quit();
	}

}
