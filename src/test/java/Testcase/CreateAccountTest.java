package Testcase;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import PageObjectModel.Account;
import PageObjectModel.CreateAccount;
import Utilis.Excel;

public class CreateAccountTest extends Baseclass {
	@Test(dataProvider="DataPro")
	public void Account2(String Name) {
		Account qs=new Account(driver);
		qs.Create();
		CreateAccount CA=new CreateAccount(driver);
		CA.Dead();
		CA.Name(Name);
		CA.Button();
		
	}
	@DataProvider(name = "DataPro")
	public String[][] getData() throws Exception {
	    String filePath = "C:\\Users\\rajat\\Desktop\\DATACRM.xlsx";
	    return Excel.getExcelData(filePath, "Sheet5");
	}

}
