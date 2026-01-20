package ConfigureAnnotation;

import static org.testng.Assert.fail;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import TestCase.DWSBaseClass;

public class WithBase extends DWSBaseClass{
	@Test
	public void tc_001(){
	String test_data ="Jwellery";
	WebElement searchfield = driver.findElement(By.id("small-searchterms"));
	searchfield.sendKeys(test_data);
	if (test_data.equals(searchfield.getDomAttribute("value"))) {
		System.out.println("Data is successfully passed.");
		
		
	}
	else {
		
		fail("data is not present and defect is found");
	}
	}

}
