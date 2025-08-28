package test_script;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import boject_repository.EmployeesPage;
import boject_repository.HomePage;
import boject_repository.ProjectPage;
import generic_utility.BaseClass;
import generic_utility.Excel_Utility;
import generic_utility.JavaUtility;
import generic_utility.WebDriverUtility;

public class CreateEmploeesTest extends BaseClass {
	
	@Test
	public void createContact() throws EncryptedDocumentException, IOException {
		HomePage home=new HomePage(driver);
		EmployeesPage employee=new EmployeesPage(driver);
		Excel_Utility excel=new Excel_Utility();
		JavaUtility java=new JavaUtility();
		WebDriverUtility webDriver=new WebDriverUtility();
		ProjectPage project=new ProjectPage(driver);
		
		int randomNum=java.randomNumber();
		
		home.getEmployees().click();
		
		employee.getAddEmployees().click();
		String name=excel.getDataFromExcel("Employees", 1, 0);
		String userName=excel.getDataFromExcel("Employees", 1, 3);
		String email=excel.getDataFromExcel("Employees", 1, 1);
		String phone=excel.getDataFromExcel("Employees", 1, 2);
		String designation=excel.getDataFromExcel("Employees", 1, 4);
		String exp=excel.getDataFromExcel("Employees", 1, 5);
		employee.getName().sendKeys(name+randomNum);
		employee.getEmail().sendKeys(email);
		employee.getPhone().sendKeys(phone);
		employee.getUserName().sendKeys(userName+randomNum);
		employee.getDesignation().sendKeys(designation);
		employee.getExperience().sendKeys(exp);
		webDriver.selectByVisibleText(employee.getProject(), "SoloLeveling83");
		employee.getAdd().click();
		
		String actMessage=employee.getSuccessMessage().getText();
		if(actMessage.contains("Successfully Created")) 
			System.out.println("Project is created");
		else
			System.out.println("Project is  created");
		
		
	}
	
	

}
