package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class NopCommerce_homepage {

	// initialize driver
	protected WebDriver driver;

	// initialize constructor
	public NopCommerce_homepage(WebDriver driver) {
		this.driver = driver;

	}

	// locators
	private By emailfield = By.xpath("//input[@name='Email']");
	private By passwordfield = By.xpath("//input[@name='Password']");
	private By remembermebtn = By.xpath("//label[contains(text(), 'Remember me?')]");
	private By loginbtn = By.xpath("//button[contains(text(), 'Log in')]");

	// action methods
	public void entercredentials(String uname, String password) throws InterruptedException {
		Thread.sleep(3200);
		driver.findElement(emailfield).clear();
		Thread.sleep(3200);
		
		driver.findElement(emailfield).sendKeys(uname);
		Thread.sleep(3200);
		
		driver.findElement(passwordfield).clear();
		Thread.sleep(3200);
		
		driver.findElement(passwordfield).sendKeys(password);
		Thread.sleep(3200);
		
		driver.findElement(remembermebtn).click();
		Thread.sleep(3200);

		driver.findElement(loginbtn).click();
		Thread.sleep(3200);

	}

}
