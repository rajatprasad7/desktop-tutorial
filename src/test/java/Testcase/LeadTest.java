package Testcase;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import PageObjectModel.Account;
import PageObjectModel.Lead;
import Utilis.Excel;

public class LeadTest  extends Baseclass{
	@Test(dataProvider = "DataPro")
	public void Leadc(String Last) {
		Account ac=new Account(driver);
		ac.Create();
		Lead ki=new Lead(driver);
	    ki.Lead();
	    ki.Last(Last);
	    ki.Button();
	}

	@DataProvider(name = "DataPro")
	public String[][] getData() throws Exception {
	    String filePath = "C:\\Users\\rajat\\Desktop\\DATACRM.xlsx";
	    return Excel.getExcelData(filePath, "Sheet7");
	}
}
