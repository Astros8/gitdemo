package com.fitpeo.api.changeEmail.changeEmail;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Email {

    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        
            
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

            driver.get("https://dashboard.fitpeo.com/");
            driver.manage().window().maximize();

            driver.findElement(By.id("email")).sendKeys("rahul.admin@fitpeo.com");
            driver.findElement(By.xpath("//button[@type='submit']")).click();

            driver.findElement(By.id("password")).sendKeys("test@1234567");
            driver.findElement(By.xpath("//button[@type='submit']")).click();

            // Navigate to patient (example locators)
            driver.findElement(By.xpath("(//button[text()='View More'])[2]")).click();
            driver.findElement(By.xpath("//span[@role='button']")).click();

            // Click edit – assume this opens a new window/tab
            driver.findElement(By.xpath("//span[@aria-label='edit']")).click();

            // --- WINDOW SWITCHING ---
            String mainWindow = driver.getWindowHandle();
          //  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            // Wait until number of windows increases to 2 (or more if your app opens multiple)
           // wait.until(ExpectedConditions.numberOfWindowsToBe(2));

            // Find the new window and switch to it
            Set<String> handles = driver.getWindowHandles();
            for (String h : handles) {
                if (!h.equals(mainWindow)) {
                    driver.switchTo().window(h);
                    break;
                }
            }

            
            String oldEmail = driver.findElement(By.id("input-email")).getAttribute("value");

            if (oldEmail != null && oldEmail.contains("@yopmail")) {
               
                String username = oldEmail.split("@")[0]; 
                
               
                String newEmail = username + "demo@fitpeo.com"; 
                
               
                WebElement emailField = driver.findElement(By.id("input-email"));
                
               
                emailField.click(); 
                emailField.sendKeys(Keys.chord(Keys.CONTROL, "a")); 
                emailField.sendKeys(Keys.DELETE); 
                //Thread.sleep(500); 
                
                
                emailField.sendKeys(newEmail);
                driver.findElement(By.xpath("//button[@type='submit']")).click();
                
            }


            
            driver.switchTo().window(mainWindow);

          

    }
}

