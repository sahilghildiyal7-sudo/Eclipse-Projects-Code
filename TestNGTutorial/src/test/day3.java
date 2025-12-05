package test;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class day3 {
	@BeforeSuite
	public void MobileLoan()
	{
		System.out.println("@BeforeSuite will print at top");
	}
	@AfterSuite
	public void MobileEmi()
	{
		System.out.println("@AfterSuite i am gonna print at last");
	}
	@Test(groups= {"Smoke"})
	public void LoanCondition()
	{
		System.out.println("Loan Condition");
	}

}
