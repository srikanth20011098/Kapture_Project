package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class NopCommerce_categorypage {

	protected WebDriver driver;

	public NopCommerce_categorypage(WebDriver driver) {
		this.driver = driver;
	}

	private By potronicsothersbtn = By.xpath(
			"(//td[contains(text(), 'Potronics >> Others')])[1]/preceding-sibling::td/child::input[@type='checkbox']");
	private By apprealbtn = By
			.xpath("(//td[contains(text(), 'Apparel')])[1]/preceding-sibling::td/child::input[@type='checkbox']");

	public void gotoPotronicsandChange() throws InterruptedException {
		Thread.sleep(3200);
		driver.findElement(potronicsothersbtn).click();
		Thread.sleep(3200);
	}

	public void gotoApparelandChange() throws InterruptedException {
		Thread.sleep(3200);
		driver.findElement(apprealbtn).click();
		Thread.sleep(3200);
		driver.findElement(By.xpath(
				"(//td[contains(text(), 'Apparel')])[1]/following-sibling::td/following-sibling::td/following-sibling::td/child::a[contains(text(), 'Edit')]"))
				.click();
		Thread.sleep(3200);
		boolean var = driver.findElement(By.xpath("//h1[contains(text(), 'Edit category details - Apparel')]"))
				.isDisplayed();
		if (var) {
			System.out.println("Navigated to the Category Details - Apparel PAGE");
		} else {
			System.out.println("Navigation Failed.");
		}
		Thread.sleep(3200);
		
		driver.findElement(By.xpath("//input[@name='Name']")).clear();
		Thread.sleep(3200);
		driver.findElement(By.xpath("//input[@name='Name']")).sendKeys("RealME");
		Thread.sleep(3200);
		
		
		WebElement frame1 = driver.findElement(By.xpath("//iframe[@id='Description_ifr']"));
		Thread.sleep(3200);
		driver.switchTo().frame(frame1);
		Thread.sleep(3200);
		driver.findElement(By.xpath("//body[@data-id='Description']")).sendKeys("Charan is Doing it");
		Thread.sleep(3200);
		
		driver.switchTo().defaultContent();
		Thread.sleep(3200);
		
		WebElement parentcategory = driver.findElement(By.xpath("//select[@id='ParentCategoryId']"));
		Thread.sleep(3200);
		Select sel = new Select(parentcategory);
		Thread.sleep(3200);
		sel.selectByVisibleText("Apparel");
		Thread.sleep(3200);
		
		driver.findElement(By.xpath("//button[@name='save']")).click();
		Thread.sleep(3200);
		
		
	}

}
