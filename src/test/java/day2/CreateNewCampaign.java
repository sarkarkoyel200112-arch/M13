package day2;

import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import genericUtilities.ExcelUtilities;
import genericUtilities.JavaUtilities;
import genericUtilities.PropertyUtilities;
import genericUtilities.SeleniumUtilities;

public class CreateNewCampaign {

    public static void main(String[] args) throws IOException, InterruptedException {

        // =========================
        // Utility Object Creation
        // =========================
        PropertyUtilities pu = new PropertyUtilities();
        ExcelUtilities eu = new ExcelUtilities();
        JavaUtilities ju = new JavaUtilities();
        SeleniumUtilities su = new SeleniumUtilities();

        // =========================
        // Read Property File Data
        // =========================
        String browser = pu.toReadDataFromPropertiesFile("browser");
        String url = pu.toReadDataFromPropertiesFile("url");
        String username = pu.toReadDataFromPropertiesFile("username");
        String password = pu.toReadDataFromPropertiesFile("password");

        // =========================
        // Read Excel Data
        // =========================
        String campaignName1 = eu.readDataFromExcel("campaign", 1, 0);
        String targetSize1 = eu.readDataFromExcel("campaign", 1, 1);

        // Add random number to avoid duplicate campaign name
        String campaignName = campaignName1 + ju.randomNumber();

        // Generate Expected Close Date
        String expectedCloseDate = ju.expectedDate();

        // =========================
        // Launch Browser
        // =========================
        WebDriver driver = null;

        if (browser.equalsIgnoreCase("chrome")) {
            ChromeOptions settings = new ChromeOptions();
            Map<String, Object> prefs = new HashMap<>();
            prefs.put("profile.password_manager_leak_detection", false);
            settings.setExperimentalOption("prefs", prefs);
            driver = new ChromeDriver(settings);
        } 
        else if (browser.equalsIgnoreCase("edge")) {
            driver = new EdgeDriver();
        } 
        else {
            System.out.println("Invalid browser");
            return;
        }

        su.maximize(driver);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        JavascriptExecutor js = (JavascriptExecutor) driver;

        // =========================
        // Open Application
        // =========================
        driver.get(url);
        System.out.println("Application opened");

        // =========================
        // Login
        // =========================
        driver.findElement(By.id("username")).sendKeys(username);
        driver.findElement(By.id("inputPassword")).sendKeys(password);
        driver.findElement(By.xpath("//button[text()='Sign In']")).click();
        System.out.println("Login successful");

        // =========================
        // Open Create Campaign Page
        // =========================
        try {
            WebElement createCampaign = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("//*[contains(text(),'Create Campaign')]")
                    )
            );
            createCampaign.click();
            System.out.println("Clicked on Create Campaign");
        } catch (Exception e) {
            System.out.println("Create Campaign element not found");
            driver.quit();
            return;
        }

        // =========================
        // Fill Campaign Form
        // =========================

        // Campaign Name
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("campaignName"))).sendKeys(campaignName);
        System.out.println("Campaign name entered: " + campaignName);

        // Campaign Status
        driver.findElement(By.name("campaignStatus")).sendKeys("Ongoing");
        System.out.println("Campaign status entered");

        // Target Size
        WebElement targetsize = driver.findElement(By.name("targetSize"));
        targetsize.clear();
        targetsize.sendKeys(targetSize1);
        System.out.println("Target size entered: " + targetSize1);

        // =========================
        // Expected Close Date (FIXED)
        // =========================
        try {
            WebElement expDateField = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.name("expectedCloseDate"))
            );

            js.executeScript("arguments[0].scrollIntoView(true);", expDateField);
            Thread.sleep(1000);

            try {
                expDateField.clear();
                expDateField.sendKeys(expectedCloseDate);
                System.out.println("Expected Close Date entered using sendKeys: " + expectedCloseDate);
            } catch (Exception e) {
                js.executeScript("arguments[0].value='" + expectedCloseDate + "';", expDateField);
                System.out.println("Expected Close Date entered using JavaScript: " + expectedCloseDate);
            }

        } catch (Exception e) {
            System.out.println("Expected Close Date field not found");
        }

        // Target Audience
        driver.findElement(By.name("targetAudience")).sendKeys("Working Professionals");
        System.out.println("Target audience entered");

        // =========================
        // Description Field (FIXED)
        // =========================
        try {
            WebElement descriptionField = wait.until(
                    ExpectedConditions.presenceOfElementLocated(By.xpath("//textarea[@name='description']"))
            );

            js.executeScript("arguments[0].scrollIntoView(true);", descriptionField);
            Thread.sleep(1000);

            try {
                descriptionField.clear();
                descriptionField.sendKeys("Campaign created through Selenium Automation");
                System.out.println("Description entered using sendKeys");
            } catch (Exception e) {
                js.executeScript("arguments[0].value='Campaign created through Selenium Automation';", descriptionField);
                System.out.println("Description entered using JavaScript");
            }

        } catch (Exception e) {
            System.out.println("Description field not found");
        }

        // =========================
        // Click Create Campaign Button
        // =========================
        try {
            WebElement createBtn = driver.findElement(By.xpath("//button[text()='Create Campaign']"));
            js.executeScript("arguments[0].scrollIntoView(true);", createBtn);
            Thread.sleep(1000);
            createBtn.click();
            System.out.println("Create Campaign button clicked");
        } catch (Exception e) {
            System.out.println("Create Campaign button not clickable");
        }

        // =========================
        // Toast Validation
        // =========================
        try {
            WebElement toastmsg = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@role='alert']"))
            );

            String msg = toastmsg.getText();
            System.out.println("Toast Message: " + msg);

            if (msg.contains(campaignName)) {
                System.out.println("Campaign is created successfully");
            } else {
                System.out.println("Campaign is not created");
            }
        } catch (Exception e) {
            System.out.println("Toast message not displayed");
        }

        // =========================
        // Logout
        // =========================
        try {
            WebElement profile = wait.until(
                    ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='user-icon']"))
            );

            Actions act = new Actions(driver);
            act.moveToElement(profile).click().perform();

            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[contains(text(),'Logout')]"))).click();
            System.out.println("Logged out successfully");
        } catch (Exception e) {
            System.out.println("Logout failed");
        }

        // =========================
        // Close Browser
        // =========================
        driver.quit();
    }
}