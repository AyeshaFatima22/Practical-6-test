package com.example;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class OpenChromeTest {

    @Test
    public void openLinkedIn() {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.linkedin.com/");
        String title = driver.getTitle();
        System.out.println("Page title is: " + title);
        assertTrue(title.contains("LinkedIn"));
        driver.quit();
    }
}
