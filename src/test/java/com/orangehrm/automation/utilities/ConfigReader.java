package com.orangehrm.automation.utilities;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * ConfigReader --------------------------------------------------------- Loads
 * config.properties ONCE into memory and provides a shared Properties object to
 * the rest of the framework.
 *
 * Uses lazy initialization with a static block so the file is read only a
 * single time, regardless of how many classes call getProperties().
 * ---------------------------------------------------------
 */
public class ConfigReader {

	private static Properties properties;

	// Path to config.properties relative to project root
	private static final String CONFIG_PATH = "src/test/resources/config/config.properties";

	static {
		try {
			FileInputStream fis = new FileInputStream(CONFIG_PATH);
			properties = new Properties();
			properties.load(fis);
			fis.close();
		} catch (IOException e) {
			throw new RuntimeException("Failed to load config.properties from path: " + CONFIG_PATH, e);
		}
	}

	/**
	 * Returns the loaded Properties object. Called by DriverFactory and any other
	 * class needing config values.
	 */
	public static Properties getProperties() {
		return properties;
	}
}