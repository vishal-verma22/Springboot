
package com.p25.main;

/*
PS:
    To understand how to create logging messages using SLF4J
    with Log4j2 in a Spring Boot application and configure
    logging through an XML configuration file.

==========================================================

Steps to Configure SLF4J with Log4j2 in Spring Boot:

1. Remove the default Logback logging dependency:
   spring-boot-starter-logging

2. Add the Log4j2 logging dependency:
   spring-boot-starter-log4j2

3. To remove Logback:
   - Open pom.xml.
   - Find the starter dependencies that bring Logback.
   - Add the exclusions tag inside those dependencies.
   - Exclude spring-boot-starter-logging using groupId and artifactId.

4. To add Log4j2:
   - Add spring-boot-starter-log4j2 dependency
     inside the dependencies tag.

5. Update the Maven project:
   Right Click Project -> Maven -> Update Project.

6. Create an XML configuration file named log4j2-spring.xml
   inside src/main/resources folder.

   Note:
   The number 2 in log4j2 is part of the Log4j version 2
   configuration filename convention.

   Correct filename: log4j2-spring.xml
   Incorrect filename: log4j-spring.xml

7. Configure Console Appender, File Appender, PatternLayout
   and Root Logger inside the XML file.

8. Create a Logger object using LoggerFactory.getLogger()
   and generate logging messages using TRACE, DEBUG,
   INFO, WARN and ERROR methods.

==========================================================

Working:

1. LoggerFactory.getLogger() is used to obtain a Logger object.
2. SLF4J acts as a logging facade (API).
3. Log4j2 acts as the actual logging implementation (backend).
4. SLF4J passes logging requests to Log4j2.
5. Log4j2 processes and displays or stores messages according
   to the logging levels and patterns configured in the XML file.

*/

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class P25_CreatingLoggingMsgUsgSlf4JWithLog4JInSpringBootUsgXmlFile_MainApp {

    public static void main(String[] args) {

        SpringApplication.run(
            P25_CreatingLoggingMsgUsgSlf4JWithLog4JInSpringBootUsgXmlFile_MainApp.class,
            args
        );

        // SLF4J Logger object create kar rahe hain.
        Logger logger = LoggerFactory.getLogger(
            P25_CreatingLoggingMsgUsgSlf4JWithLog4JInSpringBootUsgXmlFile_MainApp.class
        );

        // SLF4J ke through different logging messages generate kar rahe hain.
        logger.trace("This is TRACE message");
        logger.debug("This is DEBUG message");
        logger.info("This is INFO message");
        logger.warn("This is WARN message");
        logger.error("This is ERROR message");
    }
}
