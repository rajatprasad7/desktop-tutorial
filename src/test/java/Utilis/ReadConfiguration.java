package Utilis;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ReadConfiguration {
	String path =  System.getProperty("user.dir") + "/Configuration/config.properties";
	Properties pro;
	
	public ReadConfiguration()  {
		pro = new Properties();
		// Try-with-resources automatically closes the config file stream and reports missing/unreadable files immediately.
		try (FileInputStream fn = new FileInputStream(path)) {
			pro.load(fn);
		} catch (IOException e) {
			throw new RuntimeException("Failed to load configuration file: " + path, e);
		}
	}
	public String getUrl() {
		String  url=pro.getProperty("url");
		if(url!=null) {
		return url;
		}
		else {
			throw new  RuntimeException("url was not found ");
		}
	}
	public String getBrowser() {
		String bro=pro.getProperty("browser");
		if(bro!=null) {
			return bro;
			
		}
		else {
			throw new RuntimeException("browser was not found ");	
		}
		
	}
	public String getApiBaseUrl() {
		String apiUrl = pro.getProperty("api_base_url");
		if (apiUrl != null) {
			return apiUrl;
		} else {
			throw new RuntimeException("api_base_url was not found in config.properties");
		}
	}

	public String getDbUrl() {
		String dbUrl = pro.getProperty("db_url");
		if (dbUrl != null) {
			return dbUrl;
		} else {
			throw new RuntimeException("db_url was not found in config.properties");
		}
	}

	public String getDbUsername() {
		String dbUser = pro.getProperty("db_username");
		if (dbUser != null) {
			return dbUser;
		} else {
			throw new RuntimeException("db_username was not found in config.properties");
		}
	}

	public String getDbPassword() {
		String dbPass = pro.getProperty("db_password");
		if (dbPass != null) {
			return dbPass;
		} else {
			throw new RuntimeException("db_password was not found in config.properties");
		}
	}

}
