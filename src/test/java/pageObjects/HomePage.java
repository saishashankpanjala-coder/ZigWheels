package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage{

	public HomePage(WebDriver driver)
	{
		super(driver);
	}

	
	@FindBy(xpath = "(//i[contains(@class,'icon-down-arrow')])[3]") 
	WebElement NewBikes;
	@FindBy(xpath ="//a[@title='Upcoming Bikes']")
	WebElement UpcomingBikes;
	@FindBy(xpath = "//span[contains(text(),'MORE')]")
	WebElement More;
	@FindBy(linkText ="Used Cars") //@id=\"headerNewVNavWrap\"]/nav/ul/li[5]"
	WebElement UsedCars;
	
	public void NewBikes()
	{
		act.moveToElement(NewBikes).perform();
	    act.moveToElement(UpcomingBikes).click().build().perform();
	}
	
	
	public void More()
	{
		act.moveToElement(More).perform();
		act.moveToElement(UsedCars).click().build().perform();
	}
	
	
	
}
