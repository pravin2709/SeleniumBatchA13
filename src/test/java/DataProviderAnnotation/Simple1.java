package DataProviderAnnotation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Simple1 {
	@DataProvider(name = "login")
	public Object[][] sender(){
		Object [][] obj = new Object[3][2];
		obj [0][0] = ReadFromExcel.getData("C:\\Users\\jangl\\OneDrive\\Desktop\\Login.xlsx","Sheet",0,0);
		obj [0][1] = ReadFromExcel.getData("C:\\Users\\jangl\\OneDrive\\Desktop\\Login.xlsx","Sheet",0,1);
		obj [1][0] = ReadFromExcel.getData("C:\\Users\\jangl\\OneDrive\\Desktop\\Login.xlsx","Sheet",1,0);;
		obj [1][1] = ReadFromExcel.getData("C:\\Users\\jangl\\OneDrive\\Desktop\\Login.xlsx","Sheet",1,1);;
		obj [2][0] = ReadFromExcel.getData("C:\\Users\\jangl\\OneDrive\\Desktop\\Login.xlsx","Sheet",2,0);;
		obj [2][1] = ReadFromExcel.getData("C:\\Users\\jangl\\OneDrive\\Desktop\\Login.xlsx","Sheet",2,1);;
		return obj;
	}
	@Test(dataProvider = "login")
	public void receiver(String username,String password) throws InterruptedException {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		WebElement user = driver.findElement(By.xpath("//input[@placeholder='Username']"));
		user.sendKeys(username);
		WebElement pass = driver.findElement(By.xpath("//input[@placeholder='Password']"));
		pass.sendKeys(password);
		Thread.sleep(5000);
		driver.quit();
		
	}

}
