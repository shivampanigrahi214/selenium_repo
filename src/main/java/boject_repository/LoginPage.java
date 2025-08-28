package boject_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	WebDriver driver;
	
	@FindBy(id="username")
	private WebElement userName;
	
	@FindBy(id="inputPassword")
	private WebElement password;
	
	@FindBy(xpath="//button[text()='Sign in']")
	private WebElement signIn;
	
	public LoginPage(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}

	
	
	public WebElement getUserName() {
		return userName;
	}



	public WebElement getPassword() {
		return password;
	}



	public WebElement getSignIn() {
		return signIn;
	}



	public void performLogin(String name,String password) {
		
		getUserName().sendKeys(name);
		getPassword().sendKeys(password);
		getSignIn().click();
	}

}
