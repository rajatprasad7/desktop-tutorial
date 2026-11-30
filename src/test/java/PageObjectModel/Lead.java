package PageObjectModel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Lead {
	public WebDriver ldriver;
	public Lead(WebDriver rdriver ) {
		ldriver=rdriver;
		PageFactory.initElements(rdriver, this);
		
	}
	@FindBy(xpath="//div[@class='desktop-bar']//ul[@id='toolbar']//li[@id='quickcreatetop']//ul[@role='menu']//li//a[contains(@href,'module=Leads&action=EditView')]") private WebElement Action;

@FindBy(xpath="//input[@id='last_name']") @CacheLookup private WebElement lastName;
@FindBy(xpath="//body/div[@id='bootstrap-container']/div[@id='content']/div[@id='pagecontent']/form[@id='EditView']/div[@class='buttons']/input[1]") @CacheLookup private WebElement button;
	public void Lead() {
		Actions af= new Actions(ldriver);
		af.moveToElement(Action).build().perform();
		af.click(Action).build().perform();
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		
	}
	public void Last(String Lname) {
		lastName.sendKeys(Lname);
	}
	public void Button() {
		button.click();
	}
	

}
