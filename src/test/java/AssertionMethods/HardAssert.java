package AssertionMethods;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertNotEquals;
import static org.testng.Assert.assertNotNull;
import static org.testng.Assert.assertNull;
import static org.testng.Assert.assertTrue;

import org.testng.annotations.Test;

public class HardAssert {
	@Test
	public void main1() {
		String expected_url = "https://www.practo.com/";
		String actual_url = "https://www.practo.com/";
		assertEquals(actual_url, expected_url,"both url are not same");
		System.out.println("both url are same");
		
		
		String expected_url1 = "https://www.practo.com/";
		String actual_url1 = "https://www.practo.com/";
		
		assertNotEquals(actual_url1, expected_url1, "both url are same");
		System.out.println("both url are not same");
		
		int a = 15;
		int b = 15;
		assertTrue(a==b,"a and b value is not same");
		System.out.println("a and b value is same");
		
		int a1 = 5;
		int b1 = 6;
		
		assertFalse(a==b, " a and b value is same");
		System.out.println("a and b value is not same");
		
		String str = null;
		String str1 = "Data";
		
		assertNull(str, "str contains data");
		System.out.println("str contains null");
		
		String Name1 = "Pravin";
		String Name = null;
		
		assertNotNull(Name1,"Name contains null");
		System.out.println("Name contsins data"); 
		

	}

}

