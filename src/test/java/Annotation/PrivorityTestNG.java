package Annotation;

import java.time.Duration;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class PrivorityTestNG {
	
	
			@Test(priority = 0)
			public void rcb() {
				ChromeDriver driver = new ChromeDriver();
				driver.manage().window().maximize();
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
				driver.get("https://www.royalchallengers.com/");
				driver.quit();
			}
			@Test(priority = 1)
			public void mi() {
				ChromeDriver driver = new ChromeDriver();
				driver.manage().window().maximize();
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
				driver.get("https://www.mumbaiindians.com/");
				driver.quit();
			}
			@Test(enabled= false)
			public void csk() {
				ChromeDriver driver = new ChromeDriver();
				driver.manage().window().maximize();
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
				driver.get("https://www.chennaisuperkings.com/");
				driver.quit();
			}}
//			public static void main(String[] args) {
//				ChromeDriver driver = new ChromeDriver();
//				driver.manage().window().maximize();
//				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
//				driver.get("https://demoapps.qspiders.com/ui?scenario=1");
//				driver.quit();
//			}
			
		
			




	



