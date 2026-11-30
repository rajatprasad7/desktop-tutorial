package PageObjectModel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateTask {
	public WebDriver ldriver;
	public CreateTask(WebDriver rdriver) {
		ldriver=rdriver;
		PageFactory.initElements(rdriver, this);
	}


	  @FindBy(xpath = "//div[@class='desktop-bar']//ul[@id='toolbar']//li[@id='quickcreatetop']//a[normalize-space()='Create Tasks']")
	    @CacheLookup
	    private WebElement createTasks;

@FindBy(xpath="//input[@id='name']") @CacheLookup private WebElement name;
// HTML tag names in XPath must be lowercase ("select"), not "Select".
@FindBy(xpath="//select[@id='status']/option[@value='Completed']") @CacheLookup private WebElement notStarted;
@FindBy(xpath="//select[@id='priority']/option[@value='Medium']") @CacheLookup private WebElement high;

@FindBy(xpath="//body/div[@id='bootstrap-container']/div[@id='content']/div[@id='pagecontent']/form[@id='EditView']/div[@class='buttons']/input[1]") @CacheLookup private WebElement button;

	public void Dead() {
		Actions lp = new Actions(ldriver);
		lp.moveToElement(createTasks).build().perform();
		lp.click(createTasks).build().perform();
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
	public void Name(String Name) {
      name.sendKeys(Name);
	}
	public void NotStart() {
		notStarted.click();
	}
	public void High() {
		high.click();
	}
	public void Button() {
		button.click();
	}
	
	

}
