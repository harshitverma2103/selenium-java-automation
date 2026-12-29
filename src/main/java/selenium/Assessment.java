package selenium;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

public class Assessment {
    public static void main(String[] args) {
        ChromeDriver driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        driver.findElement(By.id("checkBoxOption2")).click();
        String optionValue = driver.findElement(By.xpath("//div/fieldset/label[@for=\'benz\']")).getText();
        System.out.println(optionValue);
        WebElement dropdown = driver.findElement(By.id("dropdown-class-example"));
        Select s = new Select(dropdown);
        s.selectByVisibleText(optionValue);
        driver.findElement(By.id("name")).sendKeys(optionValue);
        driver.findElement(By.id("alertbtn")).click();

        Alert alert = driver.switchTo().alert();
        String text = alert.getText();

        Assert.assertTrue(text.contains(optionValue));
        alert.accept();
        driver.quit();
    }
}
