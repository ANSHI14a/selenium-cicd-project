
package com.anshika.automation;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FirstSeleniumTest {

    @Test
    public void openGoogleWebsite() {

        WebDriver driver = new ChromeDriver();

        driver.get("https://www.google.com");

        String actualTitle = driver.getTitle();

        System.out.println("Page Title: " + actualTitle);

        Assert.assertTrue(
            actualTitle.contains("Google"),
            "Google website did not open!"
        );

        driver.quit();
    }
}
