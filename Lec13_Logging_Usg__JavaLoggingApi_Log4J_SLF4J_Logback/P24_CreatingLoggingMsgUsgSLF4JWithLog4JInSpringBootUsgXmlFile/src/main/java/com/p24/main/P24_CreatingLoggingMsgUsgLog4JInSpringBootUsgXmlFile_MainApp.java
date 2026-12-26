
package com.p24.main;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/*
PS:
	To understand how to create logging messages using the Log4j2 API
	in Spring Boot and configure logging through an (log4j2.xml)
	 XML configuration file.


/*
Steps to Configure Log4j2 in Spring Boot:

1. Remove the default Logback logging dependency:
   spring-boot-starter-logging

2. Add the Log4j2 logging dependency:
   spring-boot-starter-log4j2

3. To remove Logback:
   - Open pom.xml.
   - Find the spring-boot-starter dependency.
   - Add the exclusions tag inside it.
   - Exclude spring-boot-starter-logging using groupId and artifactId.

4. To add Log4j2:
   - Add spring-boot-starter-log4j2 dependency
     inside the dependencies tag.

5. 	Create an XML configuration file named log4j2.xml OR log4j2-spring.xml
    inside src/main/resources folder.
	
	Note: log4j2 mein 2 likhna XML configuration file ke naam mein compulsory hai,
		  kyunki ye Log4j version 2 ko identify karta hai. Spring Boot isi naming 
		  convention ke through configuration file ko automatically detect karta hai.
		
		  Correct filename: log4j2-spring.xml	
		  Incorrect filename: log4j-spring.xml
		  
6. Configure Console Appender, File Appender, PatternLayout
   and Root Logger inside the XML file.


7. Create Logger object using LogManager.getLogger()
   and generate logging messages using TRACE, DEBUG,
   INFO, WARN and ERROR methods.

*/

@SpringBootApplication
public class P24_CreatingLoggingMsgUsgLog4JInSpringBootUsgXmlFile_MainApp {

    public static void main(String[] args) {

        SpringApplication.run(
        		P24_CreatingLoggingMsgUsgLog4JInSpringBootUsgXmlFile_MainApp.class,
            args
        );

        // Log4j2 Logger object create kar rahe hain.
        Logger logger = LogManager.getLogger(
        		P24_CreatingLoggingMsgUsgLog4JInSpringBootUsgXmlFile_MainApp.class
        );

        // Different logging levels ke messages generate kar rahe hain.
        logger.trace("This is TRACE message");
        logger.debug("This is DEBUG message");
        logger.info("This is INFO message");
        logger.warn("This is WARN message");
        logger.error("This is ERROR message");
    }
}
