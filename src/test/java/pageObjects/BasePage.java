package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;

public class BasePage {
	
	protected WebDriver driver;
	protected Actions act;
	public BasePage(WebDriver driver)
	{
		this.driver=driver;
	    act=new Actions(driver);
		PageFactory.initElements(driver,this);
		
	}  
}
