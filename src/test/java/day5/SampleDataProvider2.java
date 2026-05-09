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

public class SampleDataProvider2 {
       @Test(dataProvider = "loginDetails")
       public void loginProgram(String UN, String PWD) throws InterruptedException {
    	   WebDriver driver = new ChromeDriver();
    	   driver.manage().window().maximize();
    	   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    	   
    	   driver.get("http://49.249.28.218:8098/");
    	   
    	   driver.findElement(By.id("username")).sendKeys(UN);
    	   driver.findElement(By.id("inputPassword")).sendKeys(PWD);
    	   Thread.sleep(1000);
    	   driver.quit();
       }
       
       @DataProvider
       public Object[][] loginDetails() throws IOException
       {
    	   FileInputStream fis = new FileInputStream("./src\\test\\resources\\M13.xlsx");
    	   Workbook wb = WorkbookFactory.create(fis);
    	   Sheet sh = wb.getSheetAt(3);
    	   int rownum = sh.getLastRowNum();
    	   Object[][] objarr = new Object[rownum][2];
    	   for(int i = 0; i < rownum; i++) {
    		   objarr[i][0] = sh.getRow(i+1).getCell(0).getStringCellValue();
    		   objarr[i][1] = sh.getRow(i+1).getCell(1).getStringCellValue();
    	   }
    	   return objarr;
    	   
       }
}
