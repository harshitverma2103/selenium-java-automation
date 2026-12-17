
package selenium;

import java.time.Duration;
import java.util.Set;
import java.util.Iterator;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;

public class WindowHandleExample {

    public static void main(String[] args) {

        ChromeDriver driver = new ChromeDriver();

        try {
            driver.manage().timeouts()
                    .implicitlyWait(Duration.ofSeconds(10));

            WebDriverWait wait = new WebDriverWait(
                    driver, Duration.ofSeconds(10));

            // Open login page
            driver.get("https://rahulshettyacademy.com/loginpagePractise/");

            // Click interview questions link
            driver.findElement(By.xpath(
                    "//a[@class='blinkingText' and @href='https://rahulshettyacademy.com/documents-request']")).click();

            // Get window handles
            Set<String> windows = driver.getWindowHandles();

            Iterator<String> it = windows.iterator();

            String parentWindow = it.next();
            String childWindow = it.next();

            // Switch to child window
            driver.switchTo().window(childWindow);

            // Extract email
            String text = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.cssSelector(".im-para.red")))
                    .getText();

            String email = text.split("at ")[1]
                    .split(" with")[0].trim();

            System.out.println("Email: " + email);

            // Switch back to parent window
            driver.switchTo().window(parentWindow);

            // Enter username and password
            driver.findElement(By.id("username"))
                    .sendKeys("rahulshettyacademy");

            driver.findElement(By.id("password"))
                    .sendKeys("Learning@830$3mK2");

            // Accept terms
            driver.findElement(By.id("terms")).click();

            // Click Sign In
            driver.findElement(By.id("signInBtn")).click();

            // Wait for successful navigation
            wait.until(ExpectedConditions.urlContains(
                    "angularpractice/shop"));

            // Verify URL
            String actualUrl = driver.getCurrentUrl();

            System.out.println("Current URL: " + actualUrl);

            Assert.assertEquals(
                    actualUrl,
                    "https://rahulshettyacademy.com/angularpractice/shop");

            System.out.println("Login successful!");

        } finally {
            driver.quit();
        }
    }
}
