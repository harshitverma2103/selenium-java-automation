
package selenium;

import java.util.Arrays;
import java.util.List;

import java.time.Duration;
import org.testng.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class AddProductToCart {

    public static void main(String[] args) {

        String[] itemNames = { "Cucumber", "Carrot", "Tomato" };
        WebDriver driver = new ChromeDriver();

        driver.get("https://rahulshettyacademy.com/seleniumPractise/");
        addItemsToCart(driver, itemNames);
        applyPromoCode(driver);
        driver.quit();
    }

    public static void addItemsToCart(WebDriver driver, String[] itemNames) {

        int numberOfItems = 0;

        List<WebElement> products = driver.findElements(By.cssSelector("h4.product-name"));
        List<String> neededItems = Arrays.asList(itemNames);

        for (WebElement product : products) {
            String productName = product.getText().split("-")[0].trim();
            if (neededItems.contains(productName)) {
                numberOfItems++;
                product.findElement(By.xpath("following-sibling::div/button")).click();
                System.out.println("Product added: " + productName);
                if (numberOfItems == itemNames.length) {
                    break;
                }
            }
        }
    }

    public static void applyPromoCode(WebDriver driver) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Click Cart
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a/img[@alt='Cart']"))).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div/button[text()='PROCEED TO CHECKOUT']")))
                .click();
        WebElement promoCode = wait
                .until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("input.promoCode")));
        promoCode.sendKeys("rahulshettyacademy");
        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("button.promoBtn"))).click();
        String message = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("span.promoInfo")))
                .getText();
        Assert.assertEquals(message, "Code applied ..!");
        System.out.println("Promo code applied successfully!");
    }
}
