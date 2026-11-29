package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class StaticDropdown2 {

    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
        driver.findElement(By.id("divpaxinfo")).click();

        Thread.sleep(2000);
        WebElement addAdult = driver.findElement(By.id("hrefIncAdt"));

        for (int i = 1; i <= 4; i++) {
            addAdult.click();
        }

        driver.findElement(By.id("btnclosepaxoption")).click();
        driver.quit();
    }
}
