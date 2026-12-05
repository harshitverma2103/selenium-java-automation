package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.Alert;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class HandleAlerts {
    public static void main(String[] args) {
        String userName = "Gunjan";
        WebDriver driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");

        WebElement nameInput = driver.findElement(By.id("name"));
        WebElement alertButton = driver.findElement(By.id("alertbtn"));
        WebElement confirmButton = driver.findElement(By.id("confirmbtn"));

        nameInput.sendKeys(userName);
        alertButton.click();

        Alert alert = driver.switchTo().alert();
        String alertMessage = alert.getText();
        Assert.assertEquals(alertMessage, "Hello Gunjan, share this practice page and share your knowledge");
        alert.accept();

        nameInput.sendKeys(userName);
        confirmButton.click();
        Alert confirmAlert = driver.switchTo().alert();
        String confirmAlertMessage = confirmAlert.getText();
        Assert.assertEquals(confirmAlertMessage, "Hello Gunjan, Are you sure you want to confirm?");
        confirmAlert.dismiss();

        driver.close();
    }
}
