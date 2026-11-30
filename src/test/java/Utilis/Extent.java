package Utilis;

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

import Testcase.Baseclass;

public class Extent extends Baseclass implements ITestListener{
	    // Shared static report fields so every TestNG listener instance uses the same Action.html report.
	    private static ExtentSparkReporter create;
	    private static ExtentReports test;
	    private static boolean isSetupDone = false;
	    ExtentTest Log;

	    public synchronized void steup() {
	        create = new ExtentSparkReporter("Action.html");
	        test = new ExtentReports();
	        test.attachReporter(create);

	        test.setSystemInfo("Browser", "Edge");
	        test.setSystemInfo("Company name", "Google");
	        test.setSystemInfo("Test Name", "Rajat");

	        create.config().setDocumentTitle("Report");
	        create.config().setReportName("testReport");
	        create.config().setTheme(Theme.DARK);
	    }

	    public synchronized void onStart(ITestContext context) {
	        // Initialize the report only once for the whole test run.
	        if (!isSetupDone) {
	            steup();
	            isSetupDone = true;
	        }
	    }

	    public void onTestSuccess(ITestResult result) {
	        // Skip logging if the report was not initialized yet.
	        if (test == null) {
	            return;
	        }
	        Log = test.createTest(result.getName());
	        Log.log(Status.PASS, MarkupHelper.createLabel("Pass", ExtentColor.GREEN));
	    }

	    public void onTestFailure(ITestResult result) {
	        System.out.println("fail");
	        // Save a screenshot named after the failed test; path stays null if driver is unavailable.
	        String path = null;
	        try {
	            path = Screenshot(result.getName());
	        } catch (Exception e) {
	            e.printStackTrace();
	        }

	        if (test == null) {
	            return;
	        }
	        Log = test.createTest(result.getName());
	        Log.log(Status.FAIL, MarkupHelper.createLabel("Fail", ExtentColor.RED));
	        // Log the Java exception/assertion error so the HTML report shows why the test failed.
	        if (result.getThrowable() != null) {
	            Log.fail(result.getThrowable());
	        }
	        // Only attach the screenshot if saving it actually succeeded.
	        if (path != null) {
	            Log.fail(MarkupHelper.createLabel("Screenshot of failed test", ExtentColor.RED));
	            Log.addScreenCaptureFromPath(path, "Failure Screenshot");
	        }
	    }

	    public void onTestSkipped(ITestResult result) {
	        if (test == null) {
	            return;
	        }
	        Log = test.createTest(result.getName());
	        Log.log(Status.SKIP, MarkupHelper.createLabel("Skipped", ExtentColor.ORANGE));
	    }

	    public void onFinish(ITestContext context) {
	        if (test != null) {
	            test.flush(); // saves the final report
	        }
	    }

}
