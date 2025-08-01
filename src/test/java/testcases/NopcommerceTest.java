package testcases;

import java.io.FileReader;
import java.io.IOException;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import pages.NopCommerce_categorypage;
import pages.NopCommerce_dashboardpage;
import pages.NopCommerce_homepage;

public class NopcommerceTest extends Base_Test {

	@Test
	public void startNOPCommerceTest() throws IOException, InterruptedException {

		FileReader fr = new FileReader(
				"C:\\Users\\Srikanth Uttarala\\OneDrive\\Desktop\\SRIKANTH DSA\\JIn_OrangeHRM2\\src\\test\\resources\\configurations\\config.properties");
		prop.load(fr);

		driver.get(prop.getProperty("nopcommerce"));
		Thread.sleep(3200);

		for (int i = 0; i <= sheet.getLastRowNum(); i++) {
			String runflag = sheet.getRow(i).getCell(5).getStringCellValue();

			if (runflag.equalsIgnoreCase("Yes")) {

				String username = sheet.getRow(i).getCell(1).getStringCellValue();
				String passwordd = sheet.getRow(i).getCell(2).getStringCellValue();

				test = extent.createTest("NOP Commerce Homepage is been Started.");

				NopCommerce_homepage nophome = new NopCommerce_homepage(driver);
				nophome.entercredentials(username, passwordd);
				takeShot("credentials entered");

				break;

			}
		}

		Thread.sleep(3000);

		NopCommerce_dashboardpage nopdash = new NopCommerce_dashboardpage(driver);
		nopdash.verifylogin();
		nopdash.gotoCategory();
		
		NopCommerce_categorypage nopcategory = new NopCommerce_categorypage(driver);
		nopcategory.gotoApparelandChange();

	}

}
