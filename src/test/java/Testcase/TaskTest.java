package Testcase;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import PageObjectModel.Account;
import PageObjectModel.CreateTask;
import Utilis.Excel;

public class TaskTest extends Baseclass{
	@Test(dataProvider = "DataPro")
	public void Task1(String Name) {
		Account aq=new Account(driver);
		aq.Create();
		CreateTask ct=new CreateTask(driver);
		ct.Dead();
		ct.Name(Name);
		ct.NotStart();
		ct.High();
		ct.Button();
		
		
	}
	@DataProvider(name = "DataPro")
	public String[][] getData() throws Exception {
	    String filePath = "C:\\Users\\rajat\\Desktop\\DATACRM.xlsx";
	    return Excel.getExcelData(filePath, "Sheet4");
	}

}
