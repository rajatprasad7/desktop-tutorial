package PageObjectModel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Calls {

	public WebDriver ldriver;
	public Calls(WebDriver rdriver) {
		ldriver=rdriver;
		PageFactory.initElements(rdriver, this);
	}

	@FindBy(xpath="//div[@class='desktop-bar']//ul[@id='toolbar']//li[@id='quickcreatetop']//ul[@role='menu']//li//a[contains(@href,'module=Calls&action=EditView')]") 
	@CacheLookup 
	private WebElement Call;
	@FindBy(xpath="//input[@id='date_start_date']") private WebElement Date;
	@FindBy(xpath="//input[@id='name']") private WebElement Name;

@FindBy(xpath="//input[@id='duration_hours']") @CacheLookup private WebElement durationHours;
@FindBy(xpath="//select[@id='direction']") @CacheLookup private WebElement inbound;

@FindBy(xpath="//body/div[@id='bootstrap-container']/div[@id='content']/div[@id='pagecontent']/form/div[@class='buttons']/input[3]") @CacheLookup private WebElement button;

	public void Dead() {
		Actions ad = new Actions(ldriver);
		ad.moveToElement(Call).build().perform();
		ad.click(Call).build().perform();
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
	public void date(String date) {
		Date.sendKeys(date);
	}
	public void Hour(String Hour) {
		durationHours.sendKeys(Hour);
	}
	public void name(String name) {
		Name.sendKeys(name);
	}
	public void Select() {
		inbound.click();
	}
	public void Button() {
		button.click();
	}
	
}
