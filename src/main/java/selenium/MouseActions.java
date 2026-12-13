package selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class MouseActions {

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        try {
            driver.manage().window().maximize();
            driver.get("https://www.amazon.in/");

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
            WebElement accountLink = wait
                    .withMessage(() -> "Amazon's Account & Lists link did not appear at " + driver.getCurrentUrl()
                            + " (page title: " + driver.getTitle() + ")")
                    .until(ExpectedConditions.visibilityOfElementLocated(By.id("nav-link-accountList")));

            new Actions(driver).moveToElement(accountLink).perform();

            wait.withMessage("Amazon's Account & Lists menu did not open after hovering")
                    .until(ExpectedConditions.visibilityOfElementLocated(By.id("nav-flyout-accountList")));
            System.out.println("Account & Lists menu opened.");
        } finally {
            driver.quit();
        }
    }
}
