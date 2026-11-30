package Testcase;

import org.testng.annotations.Test;

import PageObjectModel.Account;

public class AccountTest extends Baseclass{
	@Test
	public void test() {
		
		Account ok=new Account(driver);
		ok.Create();
		//ok.Contect();
		
		
		
		
	}

}
