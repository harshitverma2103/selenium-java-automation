package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class HandleKeyboardActions {

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.myntra.com/");

        WebElement inputBox = driver
                .findElement(By.xpath("//input[@placeholder='Search for products, brands and more']"));
        Actions a = new Actions(driver);

        a.moveToElement(inputBox).click().keyDown(Keys.SHIFT).sendKeys("hello").doubleClick().perform();
        

        // right click on an eleemnt 
        a.moveToElement(inputBox).contextClick().build().perform();
        driver.quit();
    }
}
