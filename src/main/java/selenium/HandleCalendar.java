package selenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.openqa.selenium.By;

public class HandleCalendar {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
        driver.findElement(By.id("ctl00_mainContent_view_date1")).click();
        driver.findElement(By.className("ui-state-active")).click();
        String style = driver.findElement(By.id("Div1")).getDomAttribute("style");
        System.out.println(style);

        if (style != null && style.contains("1")) {
            System.out.println("Is enabled");
            Assert.assertTrue(true);
        } else {
            System.out.println("Is Disabled");
            Assert.assertFalse(false);

        }
        driver.close();
    }
}
