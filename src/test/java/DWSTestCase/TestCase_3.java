package DWSTestCase;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class TestCase_3 extends Base {

	public static void main(String[] args) throws Exception {
		Base c1 = new TestCase_1();
		c1.precondition();

		String expected_URL = "https://demowebshop.tricentis.com/";
		String actual_URL = driver.getCurrentUrl();

		if (expected_URL.equals(actual_URL)) {
			System.out.println("I am in the targeted webpage");// pass
		} else {
			System.out.println("I am not in the targeted webpage");// faile
			driver.close();
			throw new Exception("test case is Faile");
		}

		c1.login();

		driver.findElement(By.xpath("//a[contains(text(),'Digital downloads')]")).click();
		Thread.sleep(4000);

		List<WebElement> add = driver.findElements(By.xpath("//input[@value='Add to cart']"));

		for (WebElement web : add) {
			web.click();
			Thread.sleep(2000);
		}
		Thread.sleep(4000);

		driver.findElement(By.xpath("//span[text()='Shopping cart']")).click();
		Thread.sleep(3000);

		List<WebElement> priceElems = driver.findElements(By.xpath("//span[@class='product-unit-price']"));

		double max = 0.0;
		int index = -1;

		for (WebElement webElement : priceElems) {

			double price = Double.parseDouble(webElement.getText());

			if (price > max) {
				max = price;
				index++;
			}
			
		}
		System.out.println(max);
		System.err.println(index);

		List<WebElement> removeCheckboxes = driver.findElements(By.xpath("//input[@name='removefromcart']"));

		removeCheckboxes.get(index).click();

		driver.findElement(By.xpath("//input[@name='updatecart']")).click();

		c1.logout();
		c1.postcondition();
	}
}