package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Collection;
import java.util.Properties;
import java.util.Set;

public class ReadProperties {
	Properties propertiesObj;

	public ReadProperties(String path) throws IOException {
		FileInputStream file = new FileInputStream(System.getProperty("user.dir") + path);
		propertiesObj = new Properties();
		propertiesObj.load(file);
		file.close();

	}

	public String getProperty(String key) {
		return propertiesObj.getProperty(key);
	}
	
//	Return set of  keys as strings
	public Set<String> getAllKeysAsStringSet() {
		return propertiesObj.stringPropertyNames();
	}
	
//	Return set of  keys as Objects
	public Set<Object> getAllKeysAsObjectSet() {
		return propertiesObj.keySet();
	}
	
//	Reading all values of properties
	public Collection<Object> getAllValuesAsObjectCollection() {
		return propertiesObj.values();
	}
	
	
}
