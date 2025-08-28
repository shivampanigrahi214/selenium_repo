package boject_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class EmployeesPage {
	
	@FindBy(xpath="//span[text()='Add New Employee']")
	private WebElement addEmployees;
	
	@FindBy(xpath="(//div[@class='form-group'])[5]/input")
	private WebElement name;
	
	@FindBy(xpath="(//input[@type='email'])[2]")
	private WebElement email;
	
	@FindBy(xpath="(//div[@class='form-group'])[7]/input")
	private WebElement phone;
	
	@FindBy(xpath="(//div[@class='form-group'])[8]/input")
	private WebElement userName;
	
	@FindBy(xpath="(//div[@class='form-group'])[9]/input")
	private WebElement designation;
	
	@FindBy(xpath="(//div[@class='form-group'])[10]/input")
	private WebElement experience;
	
	@FindBy(xpath="//select[@name='project']")
	private WebElement project;
	
	@FindBy(xpath="//input[@value='Add']")
	private WebElement add;
	
	@FindBy(xpath="//div[contains(text(),'Successfully Created')]")
	private WebElement successMessage;
	
	public EmployeesPage(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}

	public WebElement getAddEmployees() {
		return addEmployees;
	}

	public WebElement getName() {
		return name;
	}

	public WebElement getEmail() {
		return email;
	}

	public WebElement getPhone() {
		return phone;
	}

	public WebElement getUserName() {
		return userName;
	}

	public WebElement getDesignation() {
		return designation;
	}

	public WebElement getExperience() {
		return experience;
	}

	public WebElement getProject() {
		return project;
	}

	public WebElement getAdd() {
		return add;
	}

	public WebElement getSuccessMessage() {
		return successMessage;
	}
	
	

}
