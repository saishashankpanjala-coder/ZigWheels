package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class FaceBookSignInPage extends BasePage {
	
	public FaceBookSignInPage(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy(xpath="//span[@class=\"fnt-14\" and text()='Facebook']")
	WebElement FaceBook_Signin;
	//Window Switch happens Here 
	@FindBy(id="email")
	WebElement txt_Email;
	@FindBy(name="login")
	WebElement btn_login;
	@FindBy(xpath="//div[contains(@class,'login_error') and @role ='alert']")
	WebElement Error_Message;
	public void GoogleSignin()
	{
	 FaceBook_Signin.click();
	}
	public void Email(String email)
	{    
	    txt_Email.sendKeys(email);
	}
	public void Next()
	{
		btn_login.click();
	}
	
	public String Error()
	{
		String ErrorMessage = Error_Message.getText();
		return ErrorMessage;
	}
	
	

}
