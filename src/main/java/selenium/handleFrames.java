package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class handleFrames {
    public static void main(String[] args){
        ChromeDriver driver = new ChromeDriver();
        driver.get("https://jqueryui.com/droppable/");
        WebElement frame = driver.findElement(By.className("demo-frame"));
        driver.switchTo().frame(frame);
        WebElement box1 = driver.findElement(By.id("draggable"));
        WebElement box2 = driver.findElement(By.id("droppable"));

        Actions a = new Actions(driver);
        a.dragAndDrop(box1, box2).build().perform();
        driver.quit();
    }
}
