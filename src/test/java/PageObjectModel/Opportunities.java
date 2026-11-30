package PageObjectModel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Opportunities {

	public WebDriver ldriver;
	public Opportunities(WebDriver rdriver) {
		ldriver=rdriver;
		PageFactory.initElements(rdriver, this);
	}



@FindBy(xpath="//div[@class='desktop-bar']//ul[@id='toolbar']//li[@id='quickcreatetop']//ul[@role='menu']//li//a[contains(@href,'module=Opportunities&action=EditView')]") @CacheLookup private WebElement Opportunities;

@FindBy(xpath="//input[@id='name']") @CacheLookup private WebElement name;
@FindBy(xpath="//input[@id='account_name']") @CacheLookup private WebElement accountName;
@FindBy(xpath="//input[@id='date_closed']") @CacheLookup private WebElement dateClosed;
@FindBy(xpath="//input[@id='amount']") @CacheLookup private WebElement amount;
// HTML tag names in XPath must be lowercase ("select"), not "Select".
@FindBy(xpath="//select[@id='sales_stage']/option[@value='Qualification']") @CacheLookup private WebElement prospecting;
@FindBy(xpath="//body/div[@id='bootstrap-container']/div[@id='content']/div[@id='pagecontent']/form[@id='EditView']/div[@class='buttons']/input[1]") @CacheLookup private WebElement button;
	public void Dead() {
		Actions lp = new Actions(ldriver);
		lp.moveToElement(Opportunities).build().perform();
		lp.click(Opportunities).build().perform();
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
	public void Name(String Name) {
		name.sendKeys(Name);
	}
	public void accountName(String AccName) {
		accountName.sendKeys(AccName);
	}
	public void DataClose(String DataClose) {
		dateClosed.sendKeys(DataClose);
	}
	public void Amount(String Amount) {
	amount.sendKeys(Amount);	
	}
	public void Propecting() {
		prospecting.click();
		
	}
	public void Button() {
		button.click();
		
	}
	
	
	
	
}
