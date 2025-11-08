package utils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class BaseUtil {
	public static String getTimeAndDateString() {  
	    LocalDateTime myDateObj = LocalDateTime.now();
	    DateTimeFormatter myFormatObj = DateTimeFormatter.ofPattern("dd-MM-yyyy-HHmmss");  
	    
	    String formattedDate = myDateObj.format(myFormatObj);	    
	    return formattedDate;
	  }
}
