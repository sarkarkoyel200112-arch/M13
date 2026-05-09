package day3;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CreateCampaignPage {

    public static void main(String[] args) throws IOException {

        // Read property file
        FileInputStream fis = new FileInputStream("./src/test/resources/commondata.properties");
        Properties prop = new Properties();
        prop.load(fis);

        String browser = prop.getProperty("browser");
        String url = prop.getProperty("url");
        String username = prop.getProperty("username");
        String password = prop.getProperty("password");

        // Read Excel file
        FileInputStream fis1 = new FileInputStream("./src/test/resources/M13.xlsx");
        Workbook wb = WorkbookFactory.create(fis1);
        Sheet sh = wb.getSheetAt(1);

        String campaignName1 = sh.getRow(1).getCell(0).toString();
        String targetSize1 = sh.getRow(1).getCell(1).toString();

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

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        // Handle browser authentication popup by passing credentials in URL
        String authUrl = "http://" + username + ":" + password.replace("@", "%40") + "@49.249.28.218:8098/";
        driver.get(authUrl);

        // Website login
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("username"))).sendKeys(username);
        driver.findElement(By.id("inputPassword")).sendKeys(password);
        driver.findElement(By.xpath("//button[text()='Sign In']")).click();

        // Click Create Campaign
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[normalize-space()='Create Campaign']"))).click();

        // Enter campaign details
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("campaignName"))).sendKeys(campaignName1);

        WebElement targetsize = driver.findElement(By.name("targetSize"));
        targetsize.clear();
        targetsize.sendKeys(targetSize1);

        // Create campaign
        driver.findElement(By.xpath("//button[text()='Create Campaign']")).click();

        // Validate toast message
        WebElement toastmsg = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@role='alert']"))
        );

        String msg = toastmsg.getText();
        System.out.println("Toast Message: " + msg);

        if (msg.contains(campaignName1)) {
            System.out.println("Campaign is created");
        } else {
            System.out.println("Campaign is not created");
        }

        // Logout
        WebElement profile = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='user-icon']"))
        );

        Actions act = new Actions(driver);
        act.moveToElement(profile).click().perform();

        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[contains(text(),'Logout')]"))).click();

        driver.quit();
        wb.close();
    }
}