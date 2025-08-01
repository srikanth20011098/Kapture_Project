package testcases;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class Base_Test {

	public FileReader fr;
	public Properties prop = new Properties();

	protected WebDriver driver;
	protected ExtentReports extent;
	protected ExtentTest test;

	public Workbook workbook;
	public Sheet sheet;

	@BeforeMethod
	public void setupTest() throws InterruptedException, IOException {
		ExtentSparkReporter spark = new ExtentSparkReporter("OrangeHRMProj.html");
		extent = new ExtentReports();
		extent.attachReporter(spark);

		driver = new ChromeDriver();
		Thread.sleep(3200);
		driver.manage().window().maximize();
		Thread.sleep(3200);

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));

//		FileInputStream fis = new FileInputStream("C:\\Users\\Srikanth Uttarala\\OneDrive\\Desktop\\SRIKANTH DSA\\JIn_OrangeHRM2\\src\\test\\resources\\testdata\\OrangeHRM_TestData.xlsx");
//		XSSFWorkbook workbook = new XSSFWorkbook(fis);
//		XSSFSheet sheet = workbook.getSheetAt(0);

		FileInputStream fis = new FileInputStream(
				"C:\\\\Users\\\\Srikanth Uttarala\\\\OneDrive\\\\Desktop\\\\SRIKANTH DSA\\\\JIn_OrangeHRM2\\\\src\\\\test\\\\resources\\\\testdata\\\\OrangeHRM_TestData.xlsx");
		workbook = new XSSFWorkbook(fis);
		sheet = workbook.getSheetAt(0);

	}

	@AfterMethod
	public void tearDown() throws InterruptedException {
		extent.flush();
		Thread.sleep(2500);
//		driver.quit();

	}

	public void takeShot(String filename) throws IOException {
		File srcfile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		String filepath = "C:\\Users\\Srikanth Uttarala\\OneDrive\\Desktop\\SRIKANTH DSA\\JIn_OrangeHRM2\\Screenshots\\"
				+ filename + ".png";
		FileUtils.copyFile(srcfile, new File(filepath));
		test.addScreenCaptureFromPath(filepath);
	}

}
