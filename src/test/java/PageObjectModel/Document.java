package PageObjectModel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Document {
	public WebDriver ldriver;
	public Document(WebDriver rdriver) {
		ldriver=rdriver;
		PageFactory.initElements(rdriver, this);
	}



@FindBy(xpath="//div[@class='desktop-bar']//ul[@id='toolbar']//li[@id='quickcreatetop']//ul[@role='menu']//li//a[contains(@href,'module=Documents&action=EditView')]") @CacheLookup private WebElement createDocuments;

@FindBy(xpath="//input[@id='filename_file']") @CacheLookup private WebElement filenameFile;
@FindBy(xpath="//input[@id='document_name']") @CacheLookup private WebElement documentName;
@FindBy(xpath="//input[@name='revision']") @CacheLookup private WebElement revision;
@FindBy(xpath="//input[@id='active_date']") @CacheLookup private WebElement activeDate;
@FindBy(xpath="//body/div[@id='bootstrap-container']/div[@id='content']/div[@id='pagecontent']/form[@id='EditView']/div[@class='buttons']/input[2]") @CacheLookup private WebElement button;
	public void Dead() {
		Actions lp = new Actions(ldriver);
		lp.moveToElement(createDocuments).build().perform();
		lp.click(createDocuments).build().perform();
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
	public void File(String File) {
		filenameFile.sendKeys(File);
		
	}
	public void Document(String Document) {
		documentName.sendKeys(Document);
	}
	public void Revision(String Revision) {
		revision.sendKeys(Revision);
	}
	public void Active(String Active) {
		activeDate.sendKeys(Active);
	}
	public void Button() {
		button.click();
	}
	


}
