package boject_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProjectPage {
	
	@FindBy(xpath="//span[text()='Create Project']")
	private WebElement createProject;
	
	@FindBy(name="projectName")
	private WebElement projectName;
	
	@FindBy(name="teamSize")
	private WebElement teamSize;
	
	@FindBy(name="createdBy")
	private WebElement projectManager;
	
	@FindBy(xpath="(//select[@name=\"status\"])[2]")
	private WebElement projectStatus;
	
	@FindBy(xpath="//input[@value='Add Project']")
	private WebElement addProject;
	
	@FindBy(xpath="//div[contains(text(),'Successfully Added')]")
	private WebElement successMessage;
	
	
	public ProjectPage(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}

	public WebElement getCreateProject() {
		return createProject;
	}

	public WebElement getProjectName() {
		return projectName;
	}

	public WebElement getTeamSize() {
		return teamSize;
	}

	public WebElement getProjectManager() {
		return projectManager;
	}

	public WebElement getProjectStatus() {
		return projectStatus;
	}

	public WebElement getAddProject() {
		return addProject;
	}

	public WebElement getSuccessMessage() {
		return successMessage;
	}
	
	

}
