package com.example;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import java.time.Duration;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.io.File; // Needed for dynamic path resolution

public class SumWebTest {
    private WebDriver driver;

    @Before
    public void setup() {
        ChromeOptions options = new ChromeOptions();
        // Enable Headless mode for Jenkins CI environment [cite: 90]
        options.addArguments("--headless=new");
        // Allow access to local HTML file [cite: 92]
        options.addArguments("--allow-file-access-from-files"); 
        
        driver = new ChromeDriver(options);
    }

    /** Helper method to get the correct dynamic file URL */
    private String getFileUrl() {
        // Fix for Jenkins CI: Use a relative path and resolve it to an absolute URL
        String relativePath = "src/test/resources/sum.html";
        // Create a File object from the relative path
        File file = new File(relativePath);
        // Get the absolute path and convert it to a file:// URL format
        return "file:///" + file.getAbsolutePath();
    }
    
    // --- Test Case 1 (Original Test) ---
    @Test
    public void testSumPositiveNumbers() throws InterruptedException {
        // *** FIX APPLIED HERE: Use the dynamic URL helper method ***
        driver.get(getFileUrl());

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.presenceOfElementLocated(By.id("num1")));

        WebElement num1 = driver.findElement(By.id("num1"));
        WebElement num2 = driver.findElement(By.id("num2"));
        WebElement calcBtn = driver.findElement(By.id("calcBtn"));
        WebElement result = driver.findElement(By.id("result"));

        num1.sendKeys("10");
        num2.sendKeys("20");
        calcBtn.click();

        Thread.sleep(1000); // wait for JS to update
        String output = result.getText().trim();
        assertEquals("Sum = 30", output);
    }
    
    // --- Test Case 2 (Required for Experiment) ---
    @Test
    public void testZeroSum() throws InterruptedException {
        driver.get(getFileUrl());

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.presenceOfElementLocated(By.id("num1")));

        WebElement num1 = driver.findElement(By.id("num1"));
        WebElement num2 = driver.findElement(By.id("num2"));
        WebElement calcBtn = driver.findElement(By.id("calcBtn"));
        WebElement result = driver.findElement(By.id("result"));

        num1.sendKeys("50");
        num2.sendKeys("0");
        calcBtn.click();

        Thread.sleep(1000); 
        String output = result.getText().trim();
        assertEquals("Sum = 50", output);
    }
    
    // --- Test Case 3 (Required for Experiment) ---
    @Test
    public void testNegativeSum() throws InterruptedException {
        driver.get(getFileUrl());

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.presenceOfElementLocated(By.id("num1")));

        WebElement num1 = driver.findElement(By.id("num1"));
        WebElement num2 = driver.findElement(By.id("num2"));
        WebElement calcBtn = driver.findElement(By.id("calcBtn"));
        WebElement result = driver.findElement(By.id("result"));

        num1.sendKeys("10");
        num2.sendKeys("-50");
        calcBtn.click();

        Thread.sleep(1000); 
        String output = result.getText().trim();
        assertEquals("Sum = -40", output);
    }


    @After
    public void tearDown() {
        if (driver != null) driver.quit();
    }
}
