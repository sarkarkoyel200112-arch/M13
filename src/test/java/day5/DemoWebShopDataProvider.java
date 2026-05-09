package day5;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DemoWebShopDataProvider {
       @Test(dataProvider = "searchData", invocationCount = 2)
       public void searchContent(String searchItem) throws InterruptedException
       {
    	   WebDriver driver = new ChromeDriver();
    	   driver.manage().window().maximize();
    	   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
    	   driver.get("https://demowebshop.tricentis.com/");
    	   driver.findElement(By.id("small-searchterms")).sendKeys(searchItem);
    	   Thread.sleep(1000);
    	   driver.quit();
       }
       
       @DataProvider
       public Object[] searchData() {
    	   Object[] objarr = new Object[4];
    	   objarr[0] = "Sunglasses";
    	   objarr[1] = "T-shirt";
    	   objarr[2] = "books";
    	   objarr[3] = "jewellary";
    	   
    	   return objarr;
       }
}
