
package selenium;

import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AddProductToCart {
    public static void main(String[] args) {

        String[] itemNames = { "Cucumber", "Carrot", "Tomato" };
        int number = 0;

        WebDriver driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/seleniumPractise/");

        List<WebElement> products = driver.findElements(By.cssSelector("h4.product-name"));
        List<String> neededItems = Arrays.asList(itemNames);

        for (WebElement product : products) {
            String productName = product.getText().split("-")[0].trim();
            if (neededItems.contains(productName)) {
                number++;
                product.findElement(By.xpath("following-sibling::div/button")).click();
                System.out.println("Product added: " + productName);
                if(number == itemNames.length){
                    break;
                }
            }
        }
        driver.quit();
    }
}
