package PageObjectModel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Account {
	public WebDriver ldriver;
	public Account(WebDriver rdriver) {
		ldriver=rdriver;
		PageFactory.initElements(rdriver, this);
		
	}

@FindBy(xpath="//div[@class='desktop-bar']//a[@class='dropdown-toggle'][normalize-space()='CREATE']") @CacheLookup private WebElement cREATE;


public void Create() {
	Actions ac=new Actions(ldriver);
	ac.moveToElement(cREATE).build().perform();
	ac.click(cREATE).build().perform();
	try {
		Thread.sleep(2000);
	} catch (InterruptedException e) {
		e.printStackTrace();
	}
	
	
}


}
