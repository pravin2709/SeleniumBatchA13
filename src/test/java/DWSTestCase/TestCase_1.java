package DWSTestCase;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

public class TestCase_1 extends Base {

	public static void main(String[] args) throws Exception {
		Base c1 = new TestCase_1();
		c1.precondition();
		c1.login();
		WebElement scroll_Element = driver.findElement(By.xpath("//a[text()='$25 Virtual Gift Card']"));
		JavascriptExecutor js = (JavascriptExecutor) driver;

		js.executeScript("arguments[0].click();", scroll_Element);

		driver.findElement(By.xpath("//input[@class='recipient-name']")).sendKeys("Pravin");

		driver.findElement(By.xpath("//input[@class='recipient-email']")).sendKeys("patil@gmail.com");

		driver.findElement(By.xpath("//textarea[@class='message']")).sendKeys("this is the important for user");

		WebElement web = driver.findElement(By.xpath("//input[@class='qty-input']"));
		web.clear();
		web.sendKeys("2");

		driver.findElement(By.xpath("//input[@value='Add to cart']")).click();

		driver.findElement(By.className("cart-label")).click();

		WebElement virtualGiftCard = driver.findElement(By.xpath("(//a[text()='$25 Virtual Gift Card'])[2]"));

		if (virtualGiftCard.isDisplayed()) {
			System.out.println("add VirtualGiftCard successfull");
		} else {
			throw new Exception("not add VirtualGiftCard successfull");
		}

		c1.logout();
		c1.postcondition();
	}
}