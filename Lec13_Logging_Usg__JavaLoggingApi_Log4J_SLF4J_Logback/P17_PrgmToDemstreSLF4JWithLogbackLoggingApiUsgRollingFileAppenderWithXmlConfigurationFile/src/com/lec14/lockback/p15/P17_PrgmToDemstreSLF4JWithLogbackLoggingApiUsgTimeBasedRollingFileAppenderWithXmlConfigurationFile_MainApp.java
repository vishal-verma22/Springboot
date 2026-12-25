/*
PS:
	Program to demonstrate logging using SLF4J with Logback Logging API.


NOTE:
	=> Logback ko  akela use krna prefered nhi hai,Logback ko SLF4J ke saath use karna preferred hai, 
	=> Isliye humne Logback ka separate program nahi likha,directly SLF4J with Logcback prgm likha hai.

============================================================
NOTE: LOGBACK LOGGING FRAMEWORK
============================================================

1. WHAT IS LOGBACK?

=> Logback ek Java Logging Framework hai, jiska use
   Java application ke log messages ko generate, format
   aur store karne ke liye kiya jata hai.

=> Logging ka use application ke execution ko track karne,
   errors identify karne aur debugging karne ke liye hota hai.

=> Logback ko Ceki Gülcü ne develop kiya tha, jo Log4j
   ke original developer bhi the.

------------------------------------------------------------
2. WHY LOGBACK WAS INTRODUCED AFTER LOG4J 1.x?

=> Log4j 1.x ek popular Java Logging Framework tha.

=> Lekin time ke saath usme kuch improvements ki
   requirement thi, jaise:

   1. Better performance.
   2. Flexible configuration.
   3. Better integration with SLF4J.
   4. Improved logging features.

=> In requirements ko dhyan mein rakhkar Logback develop
   kiya gaya, jo Log4j 1.x ka successor hai.

=> Important: Logback, Log4j 2 ka successor nahi hai.
   Log4j 2 aur Logback dono separate modern logging
   frameworks hain.

------------------------------------------------------------
3. WHAT IS SLF4J?

=> SLF4J ka full form hai Simple Logging Facade for Java.

=> SLF4J ek Logging Facade hai, actual Logging Framework
   nahi hai.

=> Ye ek common interface provide karta hai jiske through
   hum different logging frameworks ka use kar sakte hain.

Example:

   SLF4J + Logback
   SLF4J + Log4j 2

=> SLF4J ki wajah se application code mein logging
   implementation change karne par minimum code changes
   ki zarurat hoti hai.

=> SLF4J logging requests ko selected logging framework
   tak forward karta hai.


------------------------------------------------------------
4. LOGGING LEVELS IN LOGBACK

=> Logging levels ka use log messages ki importance
   specify karne ke liye hota hai.

Logback mein 5 main logging levels hote hain:

1. TRACE
   => Sabse detailed logging level.
   => Program ke internal execution ko detail mein
      track karne ke liye use hota hai.

2. DEBUG
   => Debugging ke purpose se use hota hai.
   => Program ke variables aur execution details
      track karne mein helpful hai.

3. INFO
   => General information messages ke liye use hota hai.
   => Example: Application started successfully.

4. WARN
   => Warning messages ke liye use hota hai.
   => Jab koi potential problem ho, lekin application
      abhi bhi normally execute ho rahi ho.

5. ERROR
   => Error messages ke liye use hota hai.
   => Jab application mein koi error ya failure occur ho.

Logging Level Order (Lowest to Highest):

TRACE < DEBUG < INFO < WARN < ERROR

=> Agar logging level INFO set hai, toh INFO, WARN aur
   ERROR messages display honge.

=> TRACE aur DEBUG messages display nahi honge.

=> Agar logging level DEBUG set hai, toh DEBUG, INFO,
   WARN aur ERROR messages display honge.

------------------------------------------------------------
6. APPENDER

=> Appender decide karta hai ki log messages kahan output
   honge ya store honge.

Common Logback Appenders:

1. ConsoleAppender
   => Log messages console par display karta hai.

2. FileAppender
   => Log messages ko file mein store karta hai.

3. RollingFileAppender
   => Log messages ko file mein store karta hai aur
      configured conditions ke according old log files
      ko rotate karta hai.

------------------------------------------------------------
7. LAYOUT / ENCODER

=> Layout ka use log messages ka format define karne ke
   liye hota hai.

=> Logback mein PatternLayout ka use karke log messages
   ka output format customize kar sakte hain.

Example Pattern:

%d{HH:mm:ss} %-5level %logger{36} - %msg%n

Meaning:

%d         => Date and time
%-5level   => Logging level
%logger    => Logger ka name
%msg       => Actual log message
%n         => New line

=> Encoder log event ko output format mein convert karke
   appender ko provide karta hai.

------------------------------------------------------------
8. LOGBACK CONFIGURATION FILE

=> Logback ki configuration ke liye commonly
   logback.xml file ka use hota hai.

=> Is file ko project ke classpath mein rakhte hain.

=> Is file mein hum configure kar sakte hain:

   1. Logging Level
   2. Appender
   3. Output Destination
   4. Log Message Pattern
   5. File Location

------------------------------------------------------------
9. REQUIRED JAR FILES

SLF4J with Logback use karne ke liye:

1. slf4j-api-2.0.20.jar
   => SLF4J API provide karta hai.

2. logback-classic-1.5.25.jar
   => SLF4J ke saath integration provide karta hai
      aur Logback Classic implementation deta hai.

3. logback-core-1.5.25.jar
   => Logback ke core functionalities provide karta hai.

NOTE:
=> logback-classic SLF4J ka provider hai.
=> Ek application mein same time par multiple
   incompatible SLF4J providers nahi hone chahiye.

============================================================
*/

package com.lec14.lockback.p15;
/*
PS:
	Program to demonstrate logging using SLF4J with Logback
	Logging API by loading an external XML configuration file
	and storing log messages in time-based rolling log files.
	
	In this we generating log file every second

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




public class P17_PrgmToDemstreSLF4JWithLogbackLoggingApiUsgTimeBasedRollingFileAppenderWithXmlConfigurationFile_MainApp {

	public static void main(String[] args) {
		
		System.setProperty("logback.configurationFile", "com/lec17/resources/LogbackConfigurationFile.xml");
		Logger logger = LoggerFactory
				.getLogger(P17_PrgmToDemstreSLF4JWithLogbackLoggingApiUsgTimeBasedRollingFileAppenderWithXmlConfigurationFile_MainApp.class);

		System.out.println("------------Application started-----------");

		logger.debug("Debugging started");
		logger.warn("This is a warning message");
		logger.info("Application started successfully");
		logger.error("Error detected");
		logger.trace("Entering main method");
		System.out.println("------------Application finished-----------");

	}
}
