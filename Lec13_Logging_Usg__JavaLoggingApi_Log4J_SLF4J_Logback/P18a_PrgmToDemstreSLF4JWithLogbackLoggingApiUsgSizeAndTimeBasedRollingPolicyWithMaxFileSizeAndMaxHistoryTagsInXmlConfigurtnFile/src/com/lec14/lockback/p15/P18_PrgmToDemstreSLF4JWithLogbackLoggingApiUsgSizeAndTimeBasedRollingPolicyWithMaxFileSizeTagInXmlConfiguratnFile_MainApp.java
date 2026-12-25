
package com.lec14.lockback.p15;
/*
========================================================
PS:

	Program to demonstrate logging using SLF4J with Logback
	Logging API by loading an external XML configuration file
	and storing log messages in size and time-based rolling log files.

	In this program, we are generating a new log file on every new date
	and using the maxFileSize tag to set the maximum size of each log file  
	and maxHistory tag to set the maximum day to present in system of each log file .

	When the log file reaches the specified size, a new log file is generated
	with an incremented index number.


NOTE:

	New log file kab generate hogi, ye TimeBasedRollingPolicy mein %d{}
	ke andar diye gaye sabse chhote time unit par depend karta hai.
	Example: dd-MM-yyyy-hh-mm-ss mein ss (seconds) sabse chhota time
	unit hai, isliye log file har second rotate hogi. -->
   
   In this program, we are using RollingFileAppender to store
   log messages in files and TimeBasedRollingPolicy to
   automatically generate new log files based on time.
   We are also defining the log file name, rollover interval
   and log message format in the XML configuration file.

============================================================
NOTE:
============================================================

=> Logback ko SLF4J ke saath use karna preferred hai,
   isliye humne Logback ka separate program nahi likha.
   Directly SLF4J with Logback ka program likha hai.

=> Logback configuration file load karne ke liye
   System.setProperty() ka use kiya hai.

=> Isme "logback.configurationFile" key ka naam predefined
   aur fixed hai. Configuration load karte waqt isi key
   ka use karna compulsory hai. Iska naam change nahi kar
   sakte.

=> Iski value mein hum configuration file ka naam ya
   uska path specify karte hain.

============================================================
*/

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;




public class P18_PrgmToDemstreSLF4JWithLogbackLoggingApiUsgSizeAndTimeBasedRollingPolicyWithMaxFileSizeTagInXmlConfiguratnFile_MainApp {

	public static void main(String[] args) {
		
		System.setProperty("logback.configurationFile", "com/lec18/resources/LogbackConfigurationFile.xml");
		Logger logger = LoggerFactory
				.getLogger(P18_PrgmToDemstreSLF4JWithLogbackLoggingApiUsgSizeAndTimeBasedRollingPolicyWithMaxFileSizeTagInXmlConfiguratnFile_MainApp.class);

		System.out.println("------------Application started-----------");

		logger.debug("Debugging started");
		logger.warn("This is a warning message");
		logger.info("Application started successfully");
		logger.error("Error detected");
		logger.trace("Entering main method");
		System.out.println("------------Application finished-----------");

	}
}
