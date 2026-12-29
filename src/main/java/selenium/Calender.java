
package selenium;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class Calender {

    public static void main(String[] args) {

        String day = "8";
        String month = "12";
        String year = "2005";

        ChromeDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://rahulshettyacademy.com/seleniumPractise/");

        // Click Top Deals
        driver.findElement(By.linkText("Top Deals")).click();

        // Wait until child window opens
        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.numberOfWindowsToBe(2));

        // Get window handles
        Set<String> windows = driver.getWindowHandles();

        Iterator<String> it = windows.iterator();

        String parentWindow = it.next();
        String childWindow = it.next();

        // Switch to child window
        driver.switchTo().window(childWindow);

        // Enter date
        driver.findElement(By.name("month")).clear();
        driver.findElement(By.name("month")).sendKeys(month);

        driver.findElement(By.name("day")).clear();
        driver.findElement(By.name("day")).sendKeys(day);

        driver.findElement(By.name("year")).clear();
        driver.findElement(By.name("year")).sendKeys(year);

        String actualMonth = driver.findElement(By.name("month")).getAttribute("value");
        String actualDay = driver.findElement(By.name("day")).getAttribute("value");
        String actualYear = driver.findElement(By.name("year")).getAttribute("value");

        // Compare actual values with expected values
        Assert.assertEquals(actualMonth, month, "Month does not match");
        Assert.assertEquals(actualDay, day, "Day does not match");
        Assert.assertEquals(actualYear, year, "Year does not match");

        System.out.println("Date validation passed!");
        // Close browser
        driver.quit();
    }
}
