package DWSTestCase;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class TestCase_4 extends Base {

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

		   WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	        driver.get("https://demowebshop.tricentis.com/books");

	        // ---------- Sort By Dropdown ----------
	        WebElement sortBy = driver.findElement(By.id("products-orderby"));
	        readAndSelectDropdownOptions(sortBy, "Sort By");

	        // ---------- View As Dropdown ----------
	        WebElement viewAs = driver.findElement(By.id("products-viewmode"));
	        readAndSelectDropdownOptions(viewAs, "View As");

	        // ---------- Display Dropdown ----------
	        WebElement display = driver.findElement(By.id("products-pagesize"));
	        readAndSelectDropdownOptions(display, "Display");

	        driver.quit();
	    }

	    // Reusable method: select + read text
	    public static void readAndSelectDropdownOptions(WebElement dropdown, String name)
	            throws InterruptedException {

	        Select select = new Select(dropdown);
	        List<WebElement> options = select.getOptions();

	        System.out.println("---- " + name + " Dropdown Options ----");

	        for (int i = 0; i < options.size(); i++) {
	            select.selectByIndex(i);   // selecting option
	            String text = options.get(i).getText();
	            System.out.println(text);  // reading option text
	            Thread.sleep(1000);        // just to see selection
	        }

	   

	
//		c1.logout();
//		c1.postcondition();
	}
}