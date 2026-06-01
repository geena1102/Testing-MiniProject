package pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PageCheckout {
	WebDriver driver;
	WebDriverWait wait;
	@FindBy(xpath="//input[@id=\"termsofservice\"]") WebElement terms;
	@FindBy(xpath="//button[@id=\"checkout\"]") WebElement checkout;
	@FindBy(xpath="//input[@onclick=\"Billing.save()\"]") WebElement c1;
	@FindBy(xpath="//input[@onclick=\"Shipping.save()\"]") WebElement c2;
	@FindBy(xpath="//input[@onclick=\"ShippingMethod.save()\"]") WebElement c3;
	@FindBy(xpath="//input[@onclick=\"PaymentMethod.save()\"]") WebElement c4;
	@FindBy(xpath="//input[@onclick=\"PaymentInfo.save()\"]") WebElement c5;
	@FindBy(xpath="//input[@onclick=\"ConfirmOrder.save()\"]") WebElement c6;
	@FindBy(xpath="//input[@onclick=\"setLocation('/')\"]") WebElement con;
	
	public PageCheckout(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
		wait=new WebDriverWait(driver, Duration.ofSeconds(30));
	}
	public void termsService()
	{
		terms.click();
	}
	public void checkoutClick()
	{
		checkout.click();
	}
	public void C1()
	{
		wait.until(ExpectedConditions.elementToBeClickable(c1));
		c1.click();
	}
	public void C2()
	{
		wait.until(ExpectedConditions.elementToBeClickable(c2));
		c2.click();
	}
	public void C3()
	{
		wait.until(ExpectedConditions.elementToBeClickable(c3));
		c3.click();
	}
	public void C4()
	{
		wait.until(ExpectedConditions.elementToBeClickable(c4));
		c4.click();
	}
	public void C5()
	{
		wait.until(ExpectedConditions.elementToBeClickable(c5));
		c5.click();
	}
	public void C6()
	{
		wait.until(ExpectedConditions.elementToBeClickable(c6));
		c6.click();
	}
	public void Con()
	{
		wait.until(ExpectedConditions.elementToBeClickable(con));
		con.click();
	}
	

}
