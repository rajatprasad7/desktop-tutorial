package Testcase;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;


import PageObjectModel.Menu;
import Utilis.Excel;

//public class LoginTest extends Baseclass {
//@Test(dataProvider = "DataPro")
//public void LoginTest(String Name,String Key) {
//	driver.get(url);
//	Login lo=new Login(driver);
//	lo.Name(Name);
//	lo.Key(Key);
//	lo.Log();
//}
//@DataProvider(name = "DataPro")
//public String[][] getData() throws Exception {
//    String filePath = "C:\\Users\\rajat\\Desktop\\DATACRM.xlsx";
//    return Excel.getExcelData(filePath, "Sheet1");
//}
//}

public class MenuTest extends Baseclass{
	@Test
	public void  test() {
    // Open the configured site URL first; otherwise the browser starts on a blank page.
    driver.get(url);
    Menu Act=new Menu(driver);
    // Click through the top navigation menu items to verify they are clickable.
    Act.Platform();
    Act.Industries();
    Act.Industries();
Act.Resources();
Act.Pricing();
Act.Company();
    
	}
}