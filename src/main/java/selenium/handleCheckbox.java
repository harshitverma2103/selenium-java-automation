package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class handleCheckbox {
    public static void main(String[] args) throws InterruptedException{
        WebDriver driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
        driver.findElement(By.cssSelector("input[id*='friendsandfamily']")).click();
        Thread.sleep(2000);
        System.out.println(driver.findElement(By.cssSelector("input[id*='friendsandfamily']")).isSelected());

        // get count of checkbox on the page
        System.out.println(driver.findElements(By.cssSelector("input[type='checkbox']")).size());
        driver.close();
    }
}
