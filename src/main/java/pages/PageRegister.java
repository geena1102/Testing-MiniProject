package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PageRegister {
	WebDriver driver;
	@FindBy(xpath="//a[text()=\"Register\"]") WebElement reg;
	@FindBy(xpath="//input[@value=\"F\"]") WebElement gnd;
	@FindBy(xpath="//input[@id=\"FirstName\"]") WebElement fname;
	@FindBy(xpath="//input[@id=\"LastName\"]") WebElement lname;
	@FindBy(xpath="//input[@id=\"Email\"]") WebElement email;
	@FindBy(xpath="//input[@id=\"Password\"]") WebElement pass;
	@FindBy(xpath="//input[@name=\"ConfirmPassword\"]") WebElement cpass;
	@FindBy(xpath="//input[@id=\"register-button\"]") WebElement regbtn;
	@FindBy(xpath="//input[@value=\"Continue\"]") WebElement bt;
	
	public PageRegister(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	public void regButton()
	{
		reg.click();
	}
	public void gndButton()
	{
		gnd.click();
	}
	public void enterFirst(String fn)
	{
		fname.sendKeys(fn);
		
	}
	public void enterLast(String ln)
	{
		lname.sendKeys(ln);
	}
	public void enterEmail(String em)
	{
		email.sendKeys(em);
	}
	public void enterPass(String p)
	{
		pass.sendKeys(p);
	}
	public void enterCpass(String cp)
	{
		cpass.sendKeys(cp);
	}
	public void buttonReg()
	{
		regbtn.click();
	}
	public void coButton()
	{
		bt.click();
	}
	public String title()
	{
		return driver.getTitle();
	}

}
