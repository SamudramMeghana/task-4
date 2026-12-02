
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.io.FileHandler;

import java.io.File;

public class incorrectcapcha {

    public static void main(String[] args) throws Exception {

        WebDriverManager.chromedriver().setup();

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://testautomationcentral.com/demo/captcha.html");

        Thread.sleep(3000);

        System.out.println("CAPTCHA website opened successfully");

        // Enter incorrect CAPTCHA manually
        // If the demo provides a test input field, enter a wrong value here.

        // Click Submit
        driver.findElement(By.xpath("//button[contains(.,'Submit')]"))
                .click();

        Thread.sleep(3000);

        // Check the validation response

        String pageText = driver.findElement(By.tagName("body")).getText();

        if (pageText.toLowerCase().contains("invalid")) {

            System.out.println("Invalid CAPTCHA handled successfully");

        } else {

            System.out.println("Check CAPTCHA validation message");

        }

        // Screenshot

        TakesScreenshot ts = (TakesScreenshot) driver;

        File src = ts.getScreenshotAs(OutputType.FILE);

        FileHandler.copy(src,
                new File("invalid_captcha.png"));

        System.out.println("Screenshot captured successfully");

        driver.quit();
    }
}
