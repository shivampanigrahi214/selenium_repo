package generic_utility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class FileUtility {
	
	public String getDataFromProperty(String key) throws IOException {
		FileInputStream fis=new FileInputStream("./data/commondata.properties");
		
		Properties pro=new Properties();
		
		pro.load(fis);
		
		return pro.getProperty(key);
	}

}
