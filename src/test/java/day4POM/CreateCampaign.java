package day4POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateCampaign {
         public CreateCampaign(WebDriver driver)
         {
        	 PageFactory.initElements(driver, this);
         }
         
         @FindBy(name="campaignName")
         private WebElement campaignName;
         
         @FindBy(name="campaignStatus")
         private WebElement campaignStatus;
         
         @FindBy(name="targetSize")
         private WebElement targetSize;
         
         @FindBy(name="expectedCloseDate")
         private WebElement expectedCloseDate;
         
         @FindBy(xpath="//button[text()='Create Campaign']")
         private WebElement createCampaignButton;
         
         public WebElement getCampaignName()
         {
        	 return campaignName;
         }
         
         public WebElement getCampaignStatus()
         {
        	 return campaignStatus;
         }
         
         public WebElement getTargetSize()
         {
        	 return targetSize;
         }
         
         public WebElement getExpectedDate()
         {
        	 return expectedCloseDate;
         }
         
         public WebElement getCampaignButton()
         {
        	 return createCampaignButton;
         }
}
