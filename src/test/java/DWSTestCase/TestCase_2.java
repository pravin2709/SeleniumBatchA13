package DWSTestCase;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

public class TestCase_2 extends Base {

	public static void main(String[] args) throws Exception {
		Base c1 = new TestCase_1();
		c1.precondition();
		c1.login();
		
		JavascriptExecutor js = (JavascriptExecutor) driver;

		js.executeScript("window.scrollBy(0,1000);");
	    List<WebElement> followUs = driver.findElements(By.xpath("//a[@target='_blank']"));

	    String parentWindow = driver.getWindowHandle();
	    
	    for (WebElement web : followUs) {
		String str = web.getText();
		   if(str.equals("Facebook")) {
			   web.click();
			   
			   for (String win : driver.getWindowHandles()) {
		            if (!win.equals(parentWindow)) {
		                driver.switchTo().window(win);
		                break;
		            }
		        }

		        Thread.sleep(3000);
			   
			     driver.findElement(By.xpath("//span[text()='Create new account']")).click();
			 
			     for (String win : driver.getWindowHandles()) {
			            driver.switchTo().window(win);
			        }
			     
				 driver.findElement(By.name("firstname")).sendKeys("Pravin");
				 driver.findElement(By.name("lastname")).sendKeys("Jangle");
				 driver.findElement(By.id("day")).sendKeys("27");
				 driver.findElement(By.id("month")).sendKeys("09");
				 driver.findElement(By.id("year")).sendKeys("2002");
				 driver.findElement(By.xpath("html/body/div/div/div/div/div/div[2]/div/div/div/form/div[1]/div[4]/span/span[2]/label/input")).click();
				 driver.findElement(By.xpath("html/body/div/div/div/div/div/div[2]/div/div/div/form/div[1]/div[6]/div/div/input")).sendKeys("8010975966");
				 driver.findElement(By.xpath("html/body/div/div/div/div/div/div[2]/div/div/div/form/div[1]/div[8]/div/div/input")).sendKeys("20022002");
				 Thread.sleep(3000);

			     driver.close();
			     driver.switchTo().window(parentWindow);		 
		   }
		  
		}		 
		c1.logout();
		c1.postcondition();
	}
}