package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PageLogin {
	WebDriver driver;
	//@FindBy(xpath="//a[@href=\"/logout\"]") WebElement logout;
	@FindBy(xpath="//a[text()=\"Log in\"]") WebElement login;
	@FindBy(xpath="//input[@id=\"Email\"]") WebElement email;
	@FindBy(xpath="//input[@name=\"Password\"]") WebElement pass;
	@FindBy(xpath="//input[@value=\"Log in\"]") WebElement loginbtn;
	
	public PageLogin(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
//	public void logoutButton()
//	{
//		logout.click();
//	}
	public void loginButton()
	{
		login.click();
	}
	public void enterEmail(String em)
	{
		email.sendKeys(em);
	}
	public void enterPass(String p)
	{
		pass.sendKeys(p);
	}
	public boolean btnDisplay()
	{
		boolean btn=loginbtn.isDisplayed();
		return btn;
	}
	
	public void buttonLogin()
	{
		loginbtn.click();
	}
	


}
