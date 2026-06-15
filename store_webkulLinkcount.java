package com.easycalculation;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class store_webkulLinkcount {

    WebDriver driver;

    @BeforeTest
    public void Setup() {

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));

        driver.get("https://store.webkul.com/");
    }

    @Test
    public void findElementById() throws Exception {

        Thread.sleep(10000);

        System.out.println("Page Title: " + driver.getTitle());

        List<WebElement> links = driver.findElements(By.tagName("a"));

        int linkCount = links.size();
        System.out.println("Total Links: " + linkCount);

        for (WebElement link : links) {

            String text = link.getText();
            String url = link.getAttribute("href");

            if (!text.isEmpty()) {
                System.out.println("Text: " + text);
            } else {
                System.out.println("Text: [EMPTY]");
            }

            System.out.println("URL: " + url);
        }
    }

    @AfterTest
    public void tearDown() {
        driver.quit();
    }
}