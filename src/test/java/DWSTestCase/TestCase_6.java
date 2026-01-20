package DWSTestCase;

import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TestCase_6 extends Base {

    public static void main(String[] args) throws Exception {

        Base base = new TestCase_5();
        base.precondition();
        base.login();

        WebDriver driver = Base.driver;
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,1000);");

        String parentWindow = driver.getWindowHandle();

        // Get all social media links
        List<WebElement> socialLinks = driver.findElements(By.xpath("//a[@target='_blank']"));

        // Click all social media links (DO NOT CLOSE)
        for (WebElement link : socialLinks) {
            String name = link.getText();
            System.out.println("Opening: " + name);
            link.click();
            Thread.sleep(2000);
        }

        // Switch back to DWS window
        driver.switchTo().window(parentWindow);

        // Click Twitter again for Create Account
        driver.findElement(By.xpath("//a[text()='Twitter']")).click();

        // Switch to Twitter window
        for (String win : driver.getWindowHandles()) {
            if (!win.equals(parentWindow)) {
                driver.switchTo().window(win);
                break;
            }
        }

        // Click Create Account
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//span[text()='Create account']"))).click();

        // Fill registration details
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//input[@autocomplete='name']"))).sendKeys("Pravin");

        driver.findElement(By.xpath("//input[@autocomplete='email']"))
                .sendKeys("pravinjangle123@gmail.com");

        new Select(driver.findElement(By.id("SELECTOR_1"))).selectByVisibleText("October");
        new Select(driver.findElement(By.id("SELECTOR_2"))).selectByValue("4");
        new Select(driver.findElement(By.id("SELECTOR_3"))).selectByValue("2002");

        // Switch back to DWS (do NOT close other tabs)
        driver.switchTo().window(parentWindow);

        // Logout & close only DWS
        base.logout();
        base.postcondition();
    }
}
