package ConfigureAnnotation;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
@Test
public class Annotation 
{
	@BeforeSuite
	public void beforeSuit(){
		System.out.println("Before Suit");
	}
	@BeforeClass
	public void beforeClass(){
		System.out.println("Before Class");
	}
	@BeforeTest
	public void beforeTest(){
		System.out.println("BeforeTest");
	}
	@BeforeMethod
	public void beforeMethod(){
		System.out.println("BeforeMethod");
	}
	@Test
	public void test(){
		System.out.println("Test1");
	}
	@Test
	public void test2(){
		System.out.println("I am Test2");
	}
	@Test
	public void test3(){
		System.out.println("Test3");
	}
	@AfterTest
	public void afterTest(){
		System.out.println("After Test");
	}
	@AfterClass
	public void afterClass(){
		System.out.println("After Class");
	}
	@AfterMethod
	public void afterMethod(){
		System.out.println("After Method");
	}
	@AfterSuite
	public void afterSuit(){
		System.out.println("After Suit");
	}
	
	
	

}
