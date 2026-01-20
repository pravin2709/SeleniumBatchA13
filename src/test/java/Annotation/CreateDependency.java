package Annotation;


import static org.testng.Assert.fail;

import java.time.Duration;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class CreateDependency<reporeterlo> {

		@Test
		public void rcb() {
			 Reporter.log("I am rcb", true);
			ChromeDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			driver.get("https://www.royalchallengers.com/");
			driver.quit();
			
		}
		@Test
		public void mi() {
		    Reporter.log("I am MI",false);
			ChromeDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			driver.get("https://www.mumbaiindians.com/");
			driver.quit();
//			fail("Because of Umpire");
		}
		
		
		@Test
		public void csk() {
			 Reporter.log("I am Csk",true);
			ChromeDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			driver.get("https://www.chennaisuperkings.com/");
			driver.quit();
		}

	}


