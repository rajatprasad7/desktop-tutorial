package Testcase;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import PageObjectModel.Account;
import PageObjectModel.Calls;
import Utilis.Excel;

public class CallTest  extends Baseclass{
	@Test(dataProvider = "DataPro")
	public void test1(String date,String Hour,String name) {
		Account ac=new Account(driver);
		ac.Create();
		Calls cl=new Calls(driver);
		cl.Dead();
		cl.date(date);
		cl.Hour(Hour);
		cl.name(name);
		cl.Select();
		cl.Button(); 
	}
	@DataProvider(name = "DataPro")
	public String[][] getData() throws Exception {
	    String filePath = "C:\\Users\\rajat\\Desktop\\DATACRM.xlsx";
	    return Excel.getExcelData(filePath, "Sheet3");
	    
	}

}
