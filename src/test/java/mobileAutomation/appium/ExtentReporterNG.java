package mobileAutomation.appium;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalTime;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReporterNG {
	static ExtentReports extent;

	public static ExtentReports getReporterObject() {
		// TODO Auto-generated method stub
		LocalTime currentTime = LocalTime.now();
		LocalDate currentDate = LocalDate.now();
		String path = System.getProperty("user.dir") + "\\HTMLReport"+ "\\" + currentDate.getDayOfMonth() + "_"
				+ currentTime.getMinute() + "_" + "index.html";
		System.out.println(path);
		ExtentSparkReporter repoter = new ExtentSparkReporter(path);
		try {
			repoter.loadXMLConfig(System.getProperty("user.dir")+"\\src\\main\\resources\\extendReportConfig.xml");
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		repoter.config().setReportName("Appium Automation Reports");
		repoter.config().setDocumentTitle("Appium Automation Test Result");
		repoter.config().setTheme(Theme.DARK);
		extent = new ExtentReports();
		extent.attachReporter(repoter);
		extent.setSystemInfo("Vishal Gholap", "Tester");
		return extent;
	}

}
