package pageObjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class UsedCarsPage extends BasePage{
	
	public UsedCarsPage(WebDriver driver)
	{
		super(driver);
	}
	//need to use waits because its reloading when its navigating back so need fluent waits ignoring stale exception
	@FindBy(id="gs_input5")
	WebElement location;
	@FindBy(id="//a[@id='ui-id-5']")
	WebElement Location_down;
	@FindBy(id="priceFrom")
	WebElement Min_Price;
	@FindBy(xpath="priceTo")
	WebElement Max_Price; //using select i have to select 4 laks
	@FindBy(xpath="//div[@class=\"gsc_thin_scroll\"]")
	List<WebElement> Models;//Printing the Models after applying the filters
	
	
	public String Location(String location)
	{
		
		return null;
		
	}
	public int MinPrice(int minprice)
	{
		return minprice;
		
	}
	public int MaxPrice(int maxprice)
	{
		return maxprice;
		
	}
	public List<WebElement> ModelNames()
	{
		return Models;
		
	}

}
