package test;


import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseWebshop;
import pages.PageCart;
import pages.PageCheckout;
import pages.PageLogin;
import pages.PageRegister;
import pages.PageSearch;

public class TestWebshop extends BaseWebshop {
	
//	@Test(priority = 0)
//	public void test1()
//	{

//		PageRegister pr=new PageRegister(driver);
//      test=extent.createTest("Register Test");
//		pr.regButton();
//		pr.gndButton();
//		pr.enterFirst("Anusree");
//		pr.enterLast("Vinod");
//		pr.enterEmail("anuanu1103@gmail.com");
//		pr.enterPass("123456");
//		pr.enterCpass("123456");
//		pr.buttonReg();
//		pr.coButton();
//		String actual=pr.title();
//		String expected="Demo Web Shop";
//		Assert.assertEquals(actual, expected,"Titles not matching");
//		
//	}
	
	@Test(priority = 0)
	public void test2()
	{
		test=extent.createTest("Login Test");
		PageLogin pl=new PageLogin(driver);
		//pl.logoutButton();
		pl.loginButton();
		boolean d=pl.btnDisplay();
		Assert.assertTrue(d);
		pl.enterEmail("anuanu1103@gmail.com");
		pl.enterPass("123456");
		pl.buttonLogin();
	}
	@Test(priority = 1)
	public void test3()
	{
		test=extent.createTest("Search Test");
		PageSearch ps=new PageSearch(driver);
		ps.searchItem("phone");
		ps.searchBtn();
		ps.selectPosition();
		ps.selectView();
		String actual=ps.url();
		String expected="https://demowebshop.tricentis.com/search?q=phone&orderby=6&viewmode=list";
		Assert.assertEquals(actual, expected);
		
	}
	@Test(priority = 2)
	public void test4()
	{
		test=extent.createTest("Cart Test");
		PageCart pc=new PageCart(driver);
		pc.addCart();
		pc.viewCart();
	}
	@Test(priority = 3)
	public void test5()
	{
		test=extent.createTest("Checkout Test");
		PageCheckout pa=new PageCheckout(driver);
		pa.termsService();
		pa.checkoutClick();
		pa.C1();
		pa.C2();
		pa.C3();
		pa.C4();
		pa.C5();
		pa.C6();
		pa.Con();
	}
	

}
