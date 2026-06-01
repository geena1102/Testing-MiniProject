package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentHtmlReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class BaseWebshop {
	public WebDriver driver;
	String url="https://demowebshop.tricentis.com/";
	public ExtentHtmlReporter report;
	public ExtentTest test;
	public ExtentReports extent;
	@BeforeTest
	public void setup()
	{
		report=new ExtentHtmlReporter("./REPORT/ecommerce.html");
		report.config().setDocumentTitle("Automation Testing");
		report.config().setReportName("Webshop Report");
		report.config().setTheme(Theme.DARK);
		extent=new ExtentReports();
		extent.attachReporter(report);
		extent.setSystemInfo("Hostname", "Localhost");
		extent.setSystemInfo("OS", "Windows");
		extent.setSystemInfo("Browser", "Chrome");
		extent.setSystemInfo("Tester", "Geena");
		driver=new EdgeDriver();
		driver.manage().window().maximize();
		driver.get(url);
		
	}
	@AfterTest
	public void endReport()
	{
		extent.flush();
		driver.quit();
	}

}
