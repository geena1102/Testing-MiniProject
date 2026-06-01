package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PageCart {
	WebDriver driver;
	@FindBy(xpath="//input[@onclick=\"AjaxCart.addproducttocart_catalog('/addproducttocart/catalog/43/1/1    ');return false;\"]") WebElement cart;
	@FindBy(xpath="//span[text()=\"Shopping cart\"]") WebElement add;
	public PageCart(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	public void addCart()
	{
		cart.click();
	}
	public void viewCart()
	{
		add.click();
	}
	

}
