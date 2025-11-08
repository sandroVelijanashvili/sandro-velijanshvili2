import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AlertTests {

    @Test
    public void testAlertWithTextbox() {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demo.automationtesting.in/Alerts.html");

        WebElement alertTab = driver.findElement(By.xpath("//a[text()='Alert with Textbox ']"));
        alertTab.click();

        WebElement button = driver.findElement(By.xpath("//button[contains(text(),'prompt box')]"));
        button.click();

        Alert alert = driver.switchTo().alert();
        String name = "Kevin Durant";
        alert.sendKeys(name);
        alert.accept();

        WebElement result = driver.findElement(By.id("demo1"));
        Assert.assertTrue(result.getText().contains(name));

        driver.quit();
    }
}