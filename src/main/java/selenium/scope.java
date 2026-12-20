package selenium;

import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class scope {
    public static void main(String[] args) throws InterruptedException {
        ChromeDriver driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");

        // Find count of all the links
        System.out.println(driver.findElements(By.tagName("a")).size());

        // Find count of all present in the footer
        WebElement footerDriver = driver.findElement(By.id("gf-BIG"));
        System.out.println(footerDriver.findElements(By.tagName("a")).size());

        // Find links count of the first table of footer
        WebElement footerTable = footerDriver.findElement(By.xpath("//table/tbody/tr/td[1]/ul"));
        List<WebElement> links = footerTable.findElements(By.tagName("a"));

        // Print count
        System.out.println(links.size());

        // Click each link

        String originalTab = driver.getWindowHandle();

        for (int i = 0; i < links.size(); i++) {
            Set<String> oldTabs = driver.getWindowHandles();
            links.get(i).sendKeys(Keys.chord(Keys.COMMAND, Keys.ENTER));
            Thread.sleep(2000);
            Set<String> newTabs = driver.getWindowHandles();
            newTabs.removeAll(oldTabs);
            for (String tab : newTabs) {
                driver.switchTo().window(tab);
                System.out.println("Title: " + driver.getTitle());
                break;
            }
            driver.switchTo().window(originalTab);
        }
        driver.quit();
    }
}
