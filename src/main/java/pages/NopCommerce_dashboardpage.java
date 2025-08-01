package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class NopCommerce_dashboardpage {

	protected WebDriver driver;

	public NopCommerce_dashboardpage(WebDriver driver) {
		this.driver = driver;
	}

	private By categorybtn = By.xpath("//p[contains(text(), 'Categories')]");
	private By dashboardpage = By.xpath("//h1[contains(text(), 'Dashboard')]");
	private By catalogbtn = By.xpath("(//p[contains(text(), 'Catalog')])[1]");
	private By productsbtn = By.xpath("(//p[contains(text(), 'Products')])[1]");
	private By salesbtn = By.xpath("(//p[contains(text(), 'Sales')])[1]");
	private By customersbtn = By.xpath("(//p[contains(text(), 'Customers')])[1]");
	private By promotionsbtn = By.xpath("(//p[contains(text(), 'Promotions')])[1]");
	private By contentbtn = By.xpath("(//p[contains(text(), 'Content')])[1]");
	private By configurationbtn = By.xpath("(//p[contains(text(), 'Configuration')])[1]");
	private By systembtn = By.xpath("(//p[contains(text(), 'System')])[1]");
	private By reportsbtn = By.xpath("(//p[contains(text(), 'Reports')])[1]");
	private By helpbtn = By.xpath("(//p[contains(text(), 'Help')])[1]");
	private By ordersbtn = By.xpath("(//p[contains(text(), 'Orders')])[1]");
	private By shipmentsbtn = By.xpath("(//p[contains(text(), 'Shipments')])[1]");

	public void verifylogin() throws InterruptedException {
		
		Thread.sleep(2000);
		boolean value = driver.findElement(dashboardpage).isDisplayed();
		if (value) {
			System.out.println("Login Successful.");
		} else {
			System.out.println("Login Failed.");
		}
	}
	
	public void gotoCategory() throws InterruptedException {
		
		Thread.sleep(2000);
		driver.findElement(catalogbtn).click();
		Thread.sleep(3000);
		driver.findElement(categorybtn).click();
		Thread.sleep(2000);
		
		
	}

}
