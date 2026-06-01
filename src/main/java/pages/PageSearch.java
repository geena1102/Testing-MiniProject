package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class PageSearch {
	WebDriver driver;
	@FindBy(xpath="//input[@value=\"Search store\"]") WebElement search;
	@FindBy(xpath="//input[@value=\"Search\"]") WebElement searchbtn;
	@FindBy(xpath="//select[@id=\"products-orderby\"]") WebElement selectpos;
	@FindBy(xpath="//select[@name=\"products-viewmode\"]") WebElement selectview;
	public PageSearch(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	public void searchItem(String s)
	{
		search.sendKeys(s);
	}
	public void searchBtn()
	{
		searchbtn.click();
	}
	public void selectPosition()
	{
		Select sel=new Select(selectpos);
		sel.selectByIndex(2);
	}
	public void selectView()
	{
		Select sel2=new Select(selectview);
		sel2.selectByIndex(1);
	}
	public String url()
	{
		return driver.getCurrentUrl();
	}
}
