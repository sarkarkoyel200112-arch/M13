package day1;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import day4POM.CreateCampaign;
import day4POM.HomePage;
import day4POM.LoginPage;
import day6.BaseClass;

public class CreateNewCampaign extends BaseClass {

    public static void main(String[] args) {

    	ChromeOptions settings = new ChromeOptions();
		Map<String, Object> prefs = new HashMap<>();
	    prefs.put("profile.password_manager_leak_detection", false);
	    settings.setExperimentalOption("prefs", prefs);
		WebDriver driver=new ChromeDriver(settings);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("http://49.249.28.218:8098/");
		LoginPage lp = new LoginPage(driver);
		lp.getUsername().sendKeys("rmgyantra");
		lp.getPassword().sendKeys("rmgy@9999");
		lp.getLoginButton().click();
		
		HomePage hp = new HomePage(driver);
		hp.getCampaignName().click();
		
		CreateCampaign cc = new CreateCampaign(driver);
		cc.getCampaignName().sendKeys("HelloBaby");
		WebElement targetsize = cc.getTargetSize();
		targetsize.clear();
		targetsize.sendKeys("7");
		WebElement calender = cc.getExpectedDate();
		calender.clear();
		calender.sendKeys("12-05-2026");
		cc.getCampaignStatus().sendKeys("Admin");
		cc.getCampaignButton().click();
		WebElement toastmsg = hp.toastMessage();
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(toastmsg));
		String msg = toastmsg.getText();
		if(msg.contains("Arushi")) {
			System.out.println("campaign is created");
		}
		else {
			System.out.println("campaign is not created");
		}
		WebElement profile = hp.getUserIcon();
		Actions act=new Actions(driver);
		act.moveToElement(profile).click().perform();
		hp.getLogout().click();
		driver.quit(); 
 }
}