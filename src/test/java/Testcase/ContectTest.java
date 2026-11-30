package Testcase;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import PageObjectModel.Account;
import PageObjectModel.Contect;
import Utilis.Excel;

public class ContectTest extends Baseclass {
	@Test(dataProvider = "DataPro")
	public void Test3(String Lname) {
		Account ac=new Account(driver);
		ac.Create();
		
		Contect hoo=new Contect(driver);
		hoo.Conetct();
		hoo.Lname(Lname);
		hoo.Button();
	}

	@DataProvider(name = "DataPro")
	public String[][] getData() throws Exception {
	    String filePath = "C:\\Users\\rajat\\Desktop\\DATACRM.xlsx";
	    return Excel.getExcelData(filePath, "Sheet2");
	}
}
