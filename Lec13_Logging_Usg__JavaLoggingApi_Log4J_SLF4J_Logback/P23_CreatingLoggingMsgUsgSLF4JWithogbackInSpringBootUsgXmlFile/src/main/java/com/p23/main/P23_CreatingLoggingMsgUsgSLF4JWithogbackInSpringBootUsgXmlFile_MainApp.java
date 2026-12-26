
package com.p23.main;

/*
 * PS:
 * To understand how to create and display custom logging messages
 * using SLF4J with Logback in a Spring Boot application
 * by using an XML-based logging configuration file.
 *
 * ==========================================================
 *
 * Working:
 *
 * 1. LoggerFactory.getLogger() is used to obtain a Logger object.
 * 2. Logger object is used to generate logging messages.
 * 3. SLF4J acts as a logging facade.
 * 4. Logback acts as the actual logging implementation.
 * 5. Logback displays messages according to the logging levels
 *    and patterns configured in the XML file.
 *
 */

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class P23_CreatingLoggingMsgUsgSLF4JWithogbackInSpringBootUsgXmlFile_MainApp {

    public static void main(String[] args) {

        SpringApplication.run(
            P23_CreatingLoggingMsgUsgSLF4JWithogbackInSpringBootUsgXmlFile_MainApp.class,
            args
        );

        // Obtaining Logger object for the current class
        Logger logger = LoggerFactory.getLogger(
            P23_CreatingLoggingMsgUsgSLF4JWithogbackInSpringBootUsgXmlFile_MainApp.class
        );

        // Generating logging messages using SLF4J & Logback
        logger.debug("Debug message started");
        logger.warn("Warning message checking started");
        logger.info("Info message started");
    }
}
