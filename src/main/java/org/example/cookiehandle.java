package org.example;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Set;

public class cookiehandle {

    public static void main(String[] args) {

        // Step 1: Create Chrome browser instance
        WebDriver driver = new ChromeDriver();

        try {

            // Step 2: Open the website
            driver.get("https://www.google.com");

            driver.manage().window().maximize();

            System.out.println("Website opened successfully.");

            // Step 3: Retrieve all cookies
            Set<Cookie> cookies =
                    driver.manage().getCookies();

            System.out.println(
                    "Total Cookies Before Deletion: "
                            + cookies.size()
            );

            // Step 4: Display cookie details
            for (Cookie cookie : cookies) {

                System.out.println(
                        "Cookie Name: " + cookie.getName()
                );

                System.out.println(
                        "Cookie Value: " + cookie.getValue()
                );

                System.out.println("--------------------");
            }

            // Step 5: Delete all cookies
            driver.manage().deleteAllCookies();

            System.out.println("All cookies deleted.");

            // Step 6: Verify cookie deletion
            Set<Cookie> remainingCookies =
                    driver.manage().getCookies();

            System.out.println(
                    "Cookies After Deletion: "
                            + remainingCookies.size()
            );

            // Step 7: Refresh website
            driver.navigate().refresh();

            System.out.println("Website refreshed successfully.");

        } catch (Exception e) {

            System.out.println(
                    "Error: " + e.getMessage()
            );

        } finally {

            // Step 8: Close browser
            driver.quit();

            System.out.println("Browser closed.");
        }
    }
}






