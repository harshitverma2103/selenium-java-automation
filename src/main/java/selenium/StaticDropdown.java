package selenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

public class StaticDropdown {

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();

        driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
        WebElement currencyDropdown = driver.findElement(By.xpath("//div[@class= 'currency-dropdown']/select"));
        Select dropdown = new Select(currencyDropdown);
        dropdown.selectByVisibleText("USD");

        String selectedCurrency = dropdown.getFirstSelectedOption().getText();
        System.out.println(selectedCurrency);
        Assert.assertEquals(selectedCurrency, "USD", "Currency selection failed!");
        System.out.println("Test Passed: USD selected successfully");
        driver.quit();
    }
}
