package com.lec13.slf4j.p13;

import org.apache.logging.log4j.core.config.Configurator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class P13_PrgrmToDemsteSLF4JWithLog4jLogginApi_MainApp {

	public static void main(String[] args) {
		 // Load Log4j Configuration File
        Configurator.initialize(null,
                "classpath:com/lec13/resources/Log4jConfiguration.properties");

		Logger logger=LoggerFactory.getLogger(P13_PrgrmToDemsteSLF4JWithLog4jLogginApi_MainApp.class);

		System.out.println("Application started");

		logger.info("Application started successfully.");
		logger.debug("Debugging application execution.");
		logger.error("-An error occurred while processing the request.");
		logger.trace("Entering the main method.");
		logger.warn("=>This is a warning message. Please check the application.");

		System.out.println("Application finished");
	}

}
