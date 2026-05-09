package listnerUtility;

import java.io.File;
import java.io.IOException;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import day6.BaseClass;

public class ListnerImplementation implements ITestListener, ISuiteListener {

    @Override
    public void onTestFailure(ITestResult result) {

        String testName = result.getMethod().getMethodName();
        Reporter.log("===" + testName + " Execution failed", true);

        // 🔥 Get driver from BaseClass
        WebDriver driver = BaseClass.sdriver;

        // 📸 Take Screenshot
        TakesScreenshot ts = (TakesScreenshot) driver;
        File src = ts.getScreenshotAs(OutputType.FILE);

        String timestamp = new Date().toString().replace(":", "-");

        File dest = new File("./Screenshots/" + testName + "_" + timestamp + ".png");

        try {
            FileUtils.copyFile(src, dest);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void onTestStart(ITestResult result) {
        Reporter.log("===" + result.getMethod().getMethodName() + " Execution start", true);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        Reporter.log("===" + result.getMethod().getMethodName() + " Execution success", true);
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        Reporter.log("===" + result.getMethod().getMethodName() + " Execution skipped", true);
    }

    @Override
    public void onStart(ISuite suite) {
        Reporter.log("report backup", true);
    }

    @Override
    public void onFinish(ISuite suite) {
        Reporter.log("report config", true);
    }
}