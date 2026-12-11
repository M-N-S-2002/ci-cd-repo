package MitaliGroup.resources;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportsTestNG {
	
	public static ExtentReports ExtentReports()
	{
		String path = System.getProperty("user.dir")+"\\reports\\index.html";
		ExtentSparkReporter reports= new ExtentSparkReporter(path);
		reports.config().setReportName("Web Automation Results");
		reports.config().setDocumentTitle("test Results");
		
		ExtentReports extent = new ExtentReports();
		extent.attachReporter(reports);
		extent.setSystemInfo("Tester", "Smith");
		
		return extent;
		
		
	}

}
