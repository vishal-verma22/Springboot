package com.lec13.slf4j.p13;

/*
============================================================
PS:
============================================================

Program to demonstrate the use of SLF4J with Log4j 2
by providing a configuration file and storing log messages in a file.

============================================================

NOTE:
    => We can use SLF4J with Log4j 2 without changing the application code.
    => We need to add the required JAR files (dependencies) to connect SLF4J with Log4j 2.
      & We only need to change the configuration file to control the logging behaviour.


============================================================
*/

import org.apache.logging.log4j.core.config.Configurator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class P13a_PrgrmToDemsteSLF4JWithLog4jLogginApiAndStoringLogsInFile_MainApp {

	public static void main(String[] args) {
		 // Load Log4j Configuration File
        Configurator.initialize(null,
                "classpath:com/lec13/resources/Log4jConfiguration.properties");

		Logger logger=LoggerFactory.getLogger(P13a_PrgrmToDemsteSLF4JWithLog4jLogginApiAndStoringLogsInFile_MainApp.class);

		System.out.println("Application started");

		logger.info("Application started successfully.");
		logger.debug("Debugging application execution.");
		logger.error("-An error occurred while processing the request.");
		logger.trace("Entering the main method.");
		logger.warn("=>This is a warning message. Please check the application.");

		System.out.println("Application finished");
	}

}
