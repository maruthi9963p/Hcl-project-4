
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;
import java.util.Scanner;

public class captcha {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        Scanner scanner = new Scanner(System.in);

        try {

            driver.manage().window().maximize();

            // Step 1: Open CAPTCHA demo
            driver.get(
                    "https://www.google.com/recaptcha/api2/demo"
            );

            System.out.println(
                    "Website opened successfully."
            );

            // Step 2: Detect CAPTCHA iframe
            WebDriverWait wait = new WebDriverWait(
                    driver, Duration.ofSeconds(15)
            );

            wait.until(
                    ExpectedConditions.presenceOfElementLocated(
                            By.cssSelector("iframe[src*='recaptcha']")
                    )
            );

            System.out.println(
                    "CAPTCHA detected successfully."
            );

            // Step 3: Manual verification
            System.out.println(
                    "Complete CAPTCHA manually in Chrome."
            );

            System.out.println(
                    "Press Enter after completing verification."
            );

            scanner.nextLine();

            // Step 4: Check response on main page
            JavascriptExecutor js =
                    (JavascriptExecutor) driver;

            Object response = js.executeScript(
                    "var element = document.querySelector(" +
                            "'textarea[name=\"g-recaptcha-response\"]');" +
                            "return element ? element.value : '';"
            );

            String token = String.valueOf(response);

            // Step 5: Display result
            if (token != null && !token.trim().isEmpty()) {

                System.out.println(
                        "CAPTCHA response token detected."
                );

                System.out.println(
                        "CAPTCHA handling demonstration completed."
                );

            } else {

                System.out.println(
                        "CAPTCHA response not detected."
                );

                System.out.println(
                        "Please check manual verification."
                );
            }

        } catch (Exception e) {

            System.out.println(
                    "Error: " + e.getMessage()
            );

        } finally {

            driver.quit();
            scanner.close();

            System.out.println("Browser closed.");
        }
    }
}


