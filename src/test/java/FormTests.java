import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FormTests {
    @Test
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demoqa.com/automation-practice-form");

        WebElement firstName = driver.findElement(By.id("firstName"));
        firstName.sendKeys("Kevin");

        WebElement lastName = driver.findElement(By.id("lastName"));
        lastName.sendKeys("Durant");

        WebElement userEmail = driver.findElement(By.id("userEmail"));
        userEmail.sendKeys("kevinDurant35@gmail.com");

        WebElement genderChoose = driver.findElement(By.xpath("//label[text()='Male']"));
        genderChoose.click();

        WebElement number = driver.findElement(By.id("userNumber"));
        number.sendKeys("0123456789");

        WebElement DobInput = driver.findElement(By.id("dateOfBirthInput"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", DobInput);
        DobInput.click();

        WebElement selectM = driver.findElement(By.cssSelector(".react-datepicker__month-select"));
        selectM.sendKeys("March");

        WebElement selectY = driver.findElement(By.cssSelector(".react-datepicker__year-select"));
        selectY.sendKeys("1990");

        WebElement selectD = driver.findElement(By.xpath("//div[@class='react-datepicker__day react-datepicker__day--019']"));
        selectD.click();

        WebElement subjects = driver.findElement(By.id("subjectsInput"));
        subjects.sendKeys("Maths");
        subjects.sendKeys(org.openqa.selenium.Keys.ENTER);

        driver.findElement(By.xpath("//label[text()='Music']")).click();

        WebElement address = driver.findElement(By.id("currentAddress"));
        address.sendKeys("Texas, Houston");

        ((JavascriptExecutor) driver).executeScript("window.scrollBy(0,400)");

        WebElement state = driver.findElement(By.id("state"));
        state.click();
        driver.findElement(By.xpath("//div[text()='NCR']")).click();

        WebElement city = driver.findElement(By.id("city"));
        city.click();
        driver.findElement(By.xpath("//div[text()='Delhi']")).click();

        WebElement submit = driver.findElement(By.id("submit"));
        submit.click();

        WebElement modal = driver.findElement(By.className("modal-content"));
        Assert.assertTrue(modal.isDisplayed());

        String tableText = modal.getText();
        Assert.assertTrue(tableText.contains("Kevin Durant"));
        Assert.assertTrue(tableText.contains("kevinDurant35@gmail.com"));
        Assert.assertTrue(tableText.contains("Male"));
        Assert.assertTrue(tableText.contains("0123456789"));
        Assert.assertTrue(tableText.contains("Maths"));
        Assert.assertTrue(tableText.contains("Music"));
        Assert.assertTrue(tableText.contains("Texas, Houston"));

        driver.quit();
    }
}