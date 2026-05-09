package day6;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

import day4POM.HomePage;
import day4POM.LoginPage;

public class BaseClass {

    public WebDriver driver;
    public static WebDriver sdriver;

    @BeforeClass(groups= {"smoke","regression"})
    public void launchBrowser() {

        ChromeOptions settings = new ChromeOptions();
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("profile.password_manager_leak_detection", false);
        settings.setExperimentalOption("prefs", prefs);

        driver = new ChromeDriver(settings);
        sdriver = driver;
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("http://49.249.28.218:8098/");
    }

    @BeforeMethod
    public void login() {
        LoginPage lp = new LoginPage(driver);
        lp.getUsername().sendKeys("rmgyantra");
        lp.getPassword().sendKeys("rmgy@9999");
        lp.getLoginButton().click();
    }

    @AfterMethod
    public void logout() {
        HomePage hp = new HomePage(driver);
        hp.getUserIcon().click();
        hp.getLogout().click();
    }

    @AfterClass
    public void closeBrowser() {
        driver.quit();
    }
}