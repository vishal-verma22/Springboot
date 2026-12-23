package com.lec13.slf4j.p11;

/*
============================================================
PS:
============================================================

Program to demonstrate the use of SLF4J with Java Logging API
by providing a configuration file(JavaLoginApiConfiguration.properties) 
& displaying in console.
============================================================
*/

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.logging.ConsoleHandler;
import java.util.logging.LogManager;

/*
============================================================
PS:
============================================================

Program to demonstrate the use of SLF4J with Java Logging API.

NOTE:
	=> We can use Java Logging API with SLF4J without changing the application code.
	=> We only need to add the required JAR files to connect SLF4J with Java Logging API.

============================================================
SLF4J WITH JAVA LOGGING API:
============================================================

1. Introduction:

    => SLF4J is a common logging API used to generate log messages.

    => Java Logging API (JUL) is a built-in logging API in Java.

    => We can use SLF4J with Java Logging API with the help
       of slf4j-jdk14 JAR file.

    => SLF4J is used to write log messages, and Java Logging
       API handles the actual logging.


2. Required JAR Files:

    1. slf4j-api
       => Provides SLF4J classes and interfaces.

    2. slf4j-jdk14
       => Connects SLF4J with Java Logging API (JUL).


3. Working:

       Application Code
              |
              v
            SLF4J
              |
              v
         slf4j-jdk14
              |
              v
      Java Logging API
              |
              v
         Log Messages


4. Important Points:

    => Logger and LoggerFactory are provided by SLF4J.

    => slf4j-jdk14 connects SLF4J with Java Logging API.

    => Java Logging API performs the actual logging.

    => We can use SLF4J logging methods like
       info(), debug(), error(), warn() and trace().

============================================================
*/
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.Marker;
import org.slf4j.MarkerFactory;

public class P12a_PrgrmToDemsteSLF4JWithJavaLoggingApiByProvidingConfiguratnFileInJavaLogginApi_MainApp {

	public static void main(String[] args) throws IOException {

		// System.out.println(System.getProperty("user.dir"));
		InputStream is = new FileInputStream(System.getProperty("user.dir")
				+ "\\src\\com\\lec13\\slf4j\\p12a\\JavaLoginApiConfiguration.properties");
		System.out.println("Configuration Loaded");
		
		LogManager.getLogManager().readConfiguration(is);
		// LoggerFactory ka getLogger() method current class ke liye Logger object
		// provide karta hai.
		Logger logger = LoggerFactory.getLogger(
				P12a_PrgrmToDemsteSLF4JWithJavaLoggingApiByProvidingConfiguratnFileInJavaLogginApi_MainApp.class);
		System.out.println("Application started");

		logger.info("Application started successfully.");
		logger.debug("Debugging application execution.");
		logger.error("-An error occurred while processing the request.");
		logger.trace("Entering the main method.");
		logger.warn("=>This is a warning message. Please check the application.");

		System.out.println("Application finished");

	}

}
