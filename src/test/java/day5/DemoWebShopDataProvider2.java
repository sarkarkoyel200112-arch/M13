package day5;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DemoWebShopDataProvider2 {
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
       public Object[][] searchData() throws IOException {
    	   FileInputStream fis = new FileInputStream("./src/test/resources/M13.xlsx");
    	    Workbook wb = WorkbookFactory.create(fis);
    	    Sheet sh = wb.getSheetAt(4);

    	    int rowCount = sh.getLastRowNum();

    	    Object[][] objarr = new Object[rowCount][1];

    	    for (int i = 0; i < rowCount; i++) {
    	        objarr[i][0] = sh.getRow(i + 1).getCell(0).getStringCellValue();
    	    }

    	    wb.close();
    	    fis.close();

    	    return objarr;
       }
}
