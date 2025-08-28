package generic_utility;

import java.time.LocalDateTime;
import java.util.Random;

public class JavaUtility {
	
	public int randomNumber() {
		Random random=new Random();
		int randomnum=random.nextInt(200);
		
		return randomnum;
	}
	
	

}
