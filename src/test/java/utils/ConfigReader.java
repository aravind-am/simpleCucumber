package utils;

import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {
	private static Properties props;
		static {
			try(InputStream is = ConfigReader.class.getClassLoader().getResourceAsStream("config.properties")){
				props = new Properties();
				props.load(is);
			}
			catch(Exception e){
				throw new RuntimeException("Config files not loaded.");
			}
		}
		
		public static String getConfig(String properyName) {
			return props.getProperty(properyName);
		}
}
