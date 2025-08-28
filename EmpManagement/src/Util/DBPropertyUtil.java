package Util;

import java.io.InputStream;
import java.util.Properties;

public class DBPropertyUtil {
	public static Properties getProperties()
	{
	Properties properties = new Properties(); // create a object for Properties
	try (InputStream input = DBPropertyUtil.class
	.getClassLoader().getResourceAsStream("db.properties"))
	{
	properties.load(input); // try to load the property file
	}
	catch (Exception e)
	{
	e.printStackTrace(); // if not catch with exception
	}
	return properties;
	}
}

