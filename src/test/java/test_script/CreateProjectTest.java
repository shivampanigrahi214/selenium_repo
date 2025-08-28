package test_script;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
import org.testng.annotations.Test;

import boject_repository.HomePage;
import boject_repository.ProjectPage;
import generic_utility.BaseClass;
import generic_utility.Excel_Utility;
import generic_utility.JavaUtility;
import generic_utility.WebDriverUtility;

public class CreateProjectTest extends BaseClass {
	
	@Test
	public void createProject() throws EncryptedDocumentException, IOException, InterruptedException {
		HomePage home=new HomePage(driver);
		ProjectPage project=new ProjectPage(driver);
		Excel_Utility excel=new Excel_Utility();
		JavaUtility java=new JavaUtility();
		WebDriverUtility webDriver=new WebDriverUtility();
		
		int randomNum=java.randomNumber();
		
				
		home.getProjects().click();
		project.getCreateProject().click();
		String projectName=excel.getDataFromExcel("Project", 1, 0);
		project.getProjectName().sendKeys(projectName+randomNum);
		String projectManagerName=excel.getDataFromExcel("Project", 1, 1);
		project.getProjectManager().sendKeys(projectManagerName);
		project.getProjectStatus().click();
		
		webDriver.selectByVisibleText(project.getProjectStatus(), "Created");	
		project.getAddProject().click();
		
		String actMessage=project.getSuccessMessage().getText();
		if(actMessage.contains("Successfully Added")) 
			System.out.println("Project is added");
		else
			System.out.println("Project is added");
		
	}

}
