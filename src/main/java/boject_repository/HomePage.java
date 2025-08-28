package boject_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	
	@FindBy(xpath="//a[text()='Projects']")
	private WebElement projects;
	
	@FindBy(xpath="//a[text()='Employees']")
	private WebElement employees;
	
	@FindBy(xpath="(//*[local-name()='svg' and  contains(@xmlns,'http://www.w3.org')])[4]")
	private WebElement logout;
	
	public HomePage(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}

	public WebElement getProjects() {
		return projects;
	}

	public WebElement getEmployees() {
		return employees;
	}

	public WebElement getLogout() {
		return logout;
	}
	
	

}
