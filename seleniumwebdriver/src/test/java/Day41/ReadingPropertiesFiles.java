package Day41;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Collection;
import java.util.Properties;
import java.util.Set;

public class ReadingPropertiesFiles {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
	//location of properties file
	FileInputStream file = new FileInputStream(System.getProperty("user.dir")+"\\testdata\\config.properties");
	
	//create an object of properties file	
	Properties propobject = new Properties();
	propobject.load(file);   //reads the property list
	
	
	//reading the data from property file
	String url =  propobject.getProperty("appurl");
	String email =  propobject.getProperty("email");
	String password =  propobject.getProperty("password");
	String orderid =  propobject.getProperty("orderid");
	String customerid =  propobject.getProperty("customerid");
	
	System.err.println(url + " " + email+ " " +password+ " "+orderid+ " " +customerid);
	
	//reading only the  keys from property files
	Set<Object> keys = propobject.keySet();
	System.err.println("Keys:"+keys);
	
	//reading only the values from property files
	Collection<Object> values  = propobject.values();
	System.out.println("Values:"+values);
	
	file.close();
	}

}
