package day6;

import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import day4POM.CreateCampaign;
import day4POM.HomePage;

@Listeners(listnerUtility.ListnerImplementation.class)
public class CampaignTest extends BaseClass {

    @Test
    public void toCreateCampaignTest() {

        HomePage hp = new HomePage(driver);
        hp.getCampaignName().click();

        CreateCampaign cc = new CreateCampaign(driver);

        cc.getCampaignName().sendKeys("HelloBaby");
        cc.getTargetSize().clear();
        cc.getTargetSize().sendKeys("7");
        cc.getCampaignStatus().sendKeys("Admin");
        cc.getCampaignButton().click();

        WebElement toastmsg = hp.toastMessage();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(toastmsg));

        String msg = toastmsg.getText();

        if (msg.contains("HelloBaby")) {
            System.out.println("Campaign created successfully");
        } else {
            System.out.println("Campaign not created");
        }
    }

    @Test
    public void toCreateCampaignTestWithExpectedDate() {

        HomePage hp = new HomePage(driver);
        hp.getCampaignName().click();

        CreateCampaign cc = new CreateCampaign(driver);

        cc.getCampaignName().sendKeys("Arushi");
        cc.getTargetSize().clear();
        cc.getTargetSize().sendKeys("10");

        cc.getExpectedDate().clear();
        cc.getExpectedDate().sendKeys("12-05-2026");

        cc.getCampaignStatus().sendKeys("Admin");
        cc.getCampaignButton().click();

        WebElement toastmsg = hp.toastMessage();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(toastmsg));

        String msg = toastmsg.getText();

        if (msg.contains("Arushi")) {
            System.out.println("Campaign with expected date created");
        } else {
            System.out.println("Campaign not created");
        }
    }
}