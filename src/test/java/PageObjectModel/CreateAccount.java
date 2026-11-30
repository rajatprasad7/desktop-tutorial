package PageObjectModel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateAccount {

	public WebDriver ldriver;
	public CreateAccount(WebDriver rdriver) {
		ldriver=rdriver;
		PageFactory.initElements(rdriver, this);
	}



	@FindBy(xpath="//div[@class='desktop-bar']//ul[@id='toolbar']//li[@id='quickcreatetop']//ul[@role='menu']//li//a[contains(@href,'module=Accounts&action=EditView')]") @CacheLookup private WebElement Account;

@FindBy(xpath="//input[@id='name']") @CacheLookup private WebElement name;

@FindBy(xpath="//body/div[@id='bootstrap-container']/div[@id='content']/div[@id='pagecontent']/form[@id='EditView']/div[@class='buttons']/input[1]") @CacheLookup private WebElement button;
	public void Dead() {
		Actions lp = new Actions(ldriver);
		lp.moveToElement(Account).build().perform();
		lp.click(Account).build().perform();
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
 public	void Name(String Name) {
	 name.sendKeys(Name);
 }
 public void Button() {
	 button.click();
 }


}
