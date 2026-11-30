package Testcase;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import PageObjectModel.Account;
import PageObjectModel.Opportunities;
import Utilis.Excel;

public class OpportunitiesTest extends Baseclass{
	@Test(dataProvider = "DataPro")
	public void Opr1(String Name,String accountName,String DataClose ,String Amount,String Propecting) {
		Account ac=new Account(driver);
		ac.Create();
		Opportunities uj=new Opportunities(driver);
		uj.Dead();
		uj.Name(Name);
		uj.accountName(accountName);
		uj.DataClose(DataClose);
		uj.Amount(Amount);
		uj.Propecting();
		uj.Button();
	}

	@DataProvider(name = "DataPro")
	public String[][] getData() throws Exception {
	    String filePath = "C:\\Users\\rajat\\Desktop\\DATACRM.xlsx";
	    return Excel.getExcelData(filePath, "Sheet6");
	}
}
