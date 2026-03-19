package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Login 
{
	 WebDriver cdriver;
	 public Login(WebDriver rdriver)
	  {
	 	 cdriver=rdriver;
	 	 PageFactory.initElements( rdriver , this);
	 	 
	 	 
	  }
	  @FindBy(id="username")WebElement uname;
	  @FindBy(id="password")WebElement upassword;
	  @FindBy(id="submit")WebElement usubmit;
	  @FindBy(xpath="//h1[text()='Logged In Successfully']")WebElement loginsuccessful;
	  
	  public void user_name(String un)
	  {
	 	 uname.sendKeys(un);
	  }
	  public void user_password(String up)
	  {
	 	 upassword.sendKeys(up);
	  }
	  public void user_submit()
	  {
	 	 usubmit.click(); 
	  }
	  public String user_loginSuccessfull()
	  {
		String validate=  loginsuccessful.getText();
		return validate;
	  }

}
