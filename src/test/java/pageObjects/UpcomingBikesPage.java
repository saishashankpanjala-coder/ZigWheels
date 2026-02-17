package pageObjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class UpcomingBikesPage extends BasePage {
	
  public UpcomingBikesPage(WebDriver driver)
  {
	  super(driver);
  }
  
  @FindBy(xpath="//ul[contains(@class,'mk-row srp')]/li")
  List<WebElement> Upcoming_Bikes_List;
  //Upcoming Brand lo Side Scroll using Drag.
  @FindBy(xpath="//a[@title='upcoming Royal Enfield bikes' and @class='fnt-14']")
  WebElement Bike_Brand;
  @FindBy(xpath="//div[@id='carModels' or class ='col-lg-12']")
  WebElement RoyalEnfield_Brand;
  
  public List<WebElement> UpcomingBikesList()
  {
	
	return Upcoming_Bikes_List;	  
  }
	

}
