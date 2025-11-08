package com.crm.expressvisa.Genericlybrary;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.model.Report;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.google.common.io.Files;

public class ListenerImplimentation extends BaseClass  implements ITestListener  {

	public ExtentReports Report;
public ExtentTest test;
	@Override
	public void onTestStart(ITestResult result) {
		String methodname = result.getName();
		test=Report.createTest(methodname);
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		String methodname = result.getName();
		test.log(Status.PASS,methodname+"-->"+"passed");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		String name = result.getName();
		TakesScreenshot t=(TakesScreenshot) driver;
		File src = t.getScreenshotAs(OutputType.FILE);
		File dest = new File("./Screenshot"+name+".png");
	
		try {
			Files.copy(src,dest);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		String methodname = result.getName();
		test.log(Status.FAIL,methodname+"-->"+"Failled");
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		String methodname = result.getName();
		test.log(Status.SKIP,methodname+"-->"+"Skipped");
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailedButWithinSuccessPercentage(result);
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailedWithTimeout(result);
	}

	@Override
	public void onStart(ITestContext context) {
	ExtentSparkReporter Reporter=new ExtentSparkReporter("./ExtentsReport/report.html");
	Reporter.config().setDocumentTitle("Expressvisa Report");
	Reporter.config().setReportName("Express visa Execution Report");
	Reporter.config().setTheme(Theme.STANDARD);
	
	Report=new ExtentReports();
	Report.attachReporter(Reporter);
	Report.setSystemInfo("url", "http://localhost:8888");
	Report.setSystemInfo("OS", "Windows");
	Report.setSystemInfo("Browser", "Chrome");
	Report.setSystemInfo("TestEngineer", "Pilya");
	}
	@Override
	public void onFinish(ITestContext context) {
		// TODO Auto-generated method stub
		ITestListener.super.onFinish(context);
	}
	

}
