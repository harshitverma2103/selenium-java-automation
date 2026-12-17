package selenium;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;


public class windowHandlers {
    public static void main(String[] args){
        ChromeDriver driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.findElement(By.xpath("//a[text()='Multiple Windows']")).click();

        driver.findElement(By.xpath("//a[text()='Click Here']")).click();

        Set<String> windows = driver.getWindowHandles();

        Iterator<String> it = windows.iterator();
        
        String parentWindow = it.next();
        String childWindow = it.next();

        driver.switchTo().window(childWindow);
        String text1 = driver.findElement(By.xpath("//h3[text()=\'New Window\']")).getText();
        System.out.println(text1);

        driver.switchTo().window(parentWindow);
        String text2 = driver.findElement(By.xpath("//h3[text()='Opening a new window']")).getText();
        System.out.println(text2);

        driver.quit();
    }
}
