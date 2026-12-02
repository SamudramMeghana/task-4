
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.io.FileHandler;

import java.io.File;

public class CookieHandling {

    public static void main(String[] args) throws Exception {

        WebDriverManager.chromedriver().setup();

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://www.bmw.in/en/index.html?utm_source=chatgpt.com");

        Thread.sleep(3000);

        // Check cookie popup

        try {

            WebElement accept = driver.findElement(
                    By.xpath("//button[contains(translate(.,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'accept')]")
            );

            if (accept.isDisplayed()) {

                accept.click();

                System.out.println("Cookies accepted successfully");

            }

        } catch (Exception e) {

            System.out.println("Cookie popup not displayed");

        }

        Thread.sleep(2000);

        // Verify URL

        String currentUrl = driver.getCurrentUrl();

        if (currentUrl.contains("booking.com")) {

            System.out.println("Valid URL verified successfully");

        } else {

            System.out.println("URL verification failed");

        }

        // Screenshot

        TakesScreenshot ts = (TakesScreenshot) driver;

        File src = ts.getScreenshotAs(OutputType.FILE);

        FileHandler.copy(src,
                new File("cookie_test.png"));

        System.out.println("Screenshot captured successfully");

        driver.quit();
    }
}
