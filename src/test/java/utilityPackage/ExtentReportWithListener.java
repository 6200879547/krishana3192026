package utilityPackage;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import testCasePackage.BaseClass;

public class ExtentReportWithListener extends BaseClass implements ITestListener
{
	ExtentSparkReporter createReport;
	ExtentReports generateTest;
	ExtentTest createlog;
	
	void setup()
	{
		createReport =new ExtentSparkReporter("MyNewReport122025");
		generateTest=new ExtentReports();
		generateTest.attachReporter(createReport);
		
		
		generateTest.setSystemInfo("os", "Window10");
		generateTest.setSystemInfo("Browser", "Chrome");
		generateTest.setSystemInfo("Browser version", "143.0.7499.41");
		generateTest.setSystemInfo("Envirinment", "Testing");
		generateTest.setSystemInfo("User", "Krishana");
		
		createReport.config().setDocumentTitle("MyExtenetReport");
		createReport.config().setReportName("ExtentReportKK122025");
		createReport.config().setTheme(Theme.STANDARD);
		
		}
	public void onStart(ITestContext Result)
	{
		setup();
		System.out.println("onStart call");
	}
	public void onFinish(ITestContext Result)
	{
		generateTest.flush();
		System.out.println("onFinish call");
		
	}
	public void onTestStart(ITestResult Result)
	{
		System.out.println("onTestStart");
	}
	public void onTestSuccess(ITestResult Result)
	{
		createlog=generateTest.createTest(Result.getName());
		createlog.log(Status.PASS,MarkupHelper.createLabel("Testcase pass", ExtentColor.GREEN));
		
	}
	public void onTestFailure(ITestResult Result)
	{		try {
		screenShot();
		} catch (Exception e) {
	
			e.printStackTrace();
		}
		
		String path="C:\\Users\\DELL\\eclipse-workspace\\DDTFW\\Screenshots\\kk122025.png";
		createlog=generateTest.createTest(Result.getName());
		createlog.log(Status.FAIL,MarkupHelper.createLabel("Testcase fail", ExtentColor.RED));
		createlog.fail("my screenshot"+createlog.addScreenCaptureFromPath(path));
		
	}
	public void onTestSkipped(ITestResult Result)
	{
		createlog=generateTest.createTest(Result.getName());
		createlog.log(Status.SKIP,MarkupHelper.createLabel("Testcase skip", ExtentColor.BLUE));
	}
	public void onTestFailedButWithinSuccessPercentage(ITestResult Result)
	{
	
	}
	

}
