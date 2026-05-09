package day4POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
       public HomePage(WebDriver driver) {
    	   PageFactory.initElements(driver, this);
       }
       
       @FindBy(xpath="//span[text()='Create Campaign']")
       private WebElement createCampaignButton;
       
       @FindBy(xpath="//a[text()='Products']")
       private WebElement productLink;
       
       @FindBy(xpath="//div[@class='user-icon']")
       private WebElement usericon;
       
       @FindBy(xpath="//div[text()='Logout ']")
       private WebElement logout;
       
       @FindBy(xpath="//div[@role='alert']")
       private WebElement toastMessage;
       
       public WebElement getCampaignName()
       {
    	   return createCampaignButton;
       }
       
       public WebElement getProductLink()
       {
    	   return productLink;
       }
       
       public WebElement getUserIcon()
       {
    	   return usericon;
       }
       public WebElement getLogout()
       {
    	   return logout;
       }
       public WebElement toastMessage()
       {
    	   return toastMessage;
       }
}
