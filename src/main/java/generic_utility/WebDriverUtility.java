package generic_utility;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class WebDriverUtility {
	
	public void selectByVisibleText(WebElement element,String text)
	{
		Select ref=new Select(element);
		
		ref.selectByVisibleText(text);
	}

}
