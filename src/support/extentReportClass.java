package support;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import pageObjects.Actions;

public class extentReportClass extends parameters implements ITestListener {
	
	ExtentReports report = new ExtentReports();
	ExtentSparkReporter htmlReporter = new ExtentSparkReporter("report/myReport.html");
	ExtentTest extentTest ;
	Actions actions = new Actions();
	
	public void onTestStart(ITestResult result) {
		report.attachReporter(htmlReporter);
		extentTest = report.createTest(result.getMethod().getMethodName());
		extentTest.log(Status.INFO, "The test start");
	}
	
	public void onTestSuccess(ITestResult result) {
		extentTest.log(Status.PASS, "The test pass");
	}
	
	public void onTestFailure(ITestResult result) {
		
		TakesScreenshot ts = (TakesScreenshot) driver;
		
		File source = ts.getScreenshotAs(OutputType.FILE);
        String destinationpath = System.getProperty("user.dir") + File.separator + "screenshots" + 
		File.separator  + result.getName() + ".png";
	
        File finalDestination = new File(destinationpath);
        
		try {
			FileUtils.copyFile(source, finalDestination);
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		extentTest.log(Status.FAIL, "The test fail , see the screenshot please")
		.addScreenCaptureFromPath(destinationpath);
		
	}
	
	public void onFinish(ITestContext context) {
		extentTest.log(Status.INFO, "The test finished");
		report.flush();
	}
}
