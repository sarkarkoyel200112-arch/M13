package day3;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CreateNewProduct {

    public static void main(String[] args) throws IOException, InterruptedException {

        // =========================
        // READ DATA FROM EXCEL
        // =========================
        FileInputStream fis = new FileInputStream("./src/test/resources/M13.xlsx");
        Workbook wb = WorkbookFactory.create(fis);
        Sheet sh = wb.getSheet("Product");

        DataFormatter df = new DataFormatter();

        String productName = df.formatCellValue(sh.getRow(1).getCell(0));
        String price = df.formatCellValue(sh.getRow(1).getCell(1));
        String quantity = df.formatCellValue(sh.getRow(1).getCell(2));
        String category = df.formatCellValue(sh.getRow(1).getCell(3));
        String vendor = df.formatCellValue(sh.getRow(1).getCell(4));

        System.out.println("Product Name: " + productName);
        System.out.println("Price: " + price);
        System.out.println("Quantity: " + quantity);
        System.out.println("Category: " + category);
        System.out.println("Vendor: " + vendor);

        // =========================
        // BROWSER SETUP
        // =========================
        ChromeOptions settings = new ChromeOptions();
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("profile.password_manager_leak_detection", false);
        settings.setExperimentalOption("prefs", prefs);

        WebDriver driver = new ChromeDriver(settings);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        // =========================
        // OPEN APPLICATION
        // =========================
        driver.get("http://rmgyantra:rmgy%409999@49.249.28.218:8098/");

        // =========================
        // LOGIN
        // =========================
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("username"))).sendKeys("rmgyantra");
        driver.findElement(By.id("inputPassword")).sendKeys("rmgy@9999");
        driver.findElement(By.xpath("//button[text()='Sign In']")).click();

        // =========================
        // NAVIGATE TO PRODUCT PAGE
        // =========================
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Products']"))).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Add Product']"))).click();

        // =========================
        // CREATE PRODUCT
        // =========================
        CreateProductPage cpp = new CreateProductPage(driver);
        cpp.createProduct(productName, price, quantity, category, vendor);

        // =========================
        // VALIDATION
        // =========================
        WebElement toastmsg = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@role='alert']"))
        );

        String msg = toastmsg.getText();
        System.out.println("Toast Message: " + msg);

        if (msg.contains(productName)) {
            System.out.println("Product is created successfully");
        } else {
            System.out.println("Product is NOT created");
        }

        // =========================
        // LOGOUT
        // =========================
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