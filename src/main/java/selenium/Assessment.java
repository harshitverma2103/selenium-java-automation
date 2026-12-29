package selenium;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

/**
 * Assessment: read a value from the page at runtime and reuse it across UI elements
 * without hardcoding it.
 *
 * Select a checkbox, grab its label text, then use that same text to pick the dropdown
 * option, fill in the name field and verify the message shown in the alert.
 */
public class Assessment {
    public static void main(String[] args) {
        ChromeDriver driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        // Step 1: Select the second checkbox
        driver.findElement(By.id("checkBoxOption2")).click();

        // Step 2: Read the label of the selected checkbox; every later step reuses this value
        // (the label's "for" attribute on this page is "benz", so update it if the checkbox changes)
        String optionValue = driver.findElement(By.xpath("//div/fieldset/label[@for=\'benz\']")).getText();
        System.out.println(optionValue);

        // Step 3: Select the dropdown option whose visible text matches the label
        WebElement dropdown = driver.findElement(By.id("dropdown-class-example"));
        Select s = new Select(dropdown);
        s.selectByVisibleText(optionValue);

        // Step 4: Enter the same text in the name field and trigger the alert
        driver.findElement(By.id("name")).sendKeys(optionValue);
        driver.findElement(By.id("alertbtn")).click();

        // Step 5: Switch to the JavaScript alert and read its message
        Alert alert = driver.switchTo().alert();
        String text = alert.getText();

        // Step 6: Verify the alert message contains the label text, then accept it
        Assert.assertTrue(text.contains(optionValue));
        alert.accept();

        // Close the browser and end the session
        driver.quit();
    }
}
