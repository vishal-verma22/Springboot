package com.p20.main;
/*
 * PS:
 * To understand how to modify the default logging configuration
 * provided by Spring Boot using the application.properties file
 * and how to store log messages in an external file by configuring
 * the file name and customizing the logging patterns for both
 * console and file output.
 
Note:
  
 application.properties file is already provided by Spring Boot
 in the src/main/resources folder.
 We do not need to create it manually if it already exists.
 We just need to modify the existing file as required.
 
 
 * application.properties is generally used for simple configurations.
 * For complex or hierarchical configurations, we can use application.yml.
 * For advanced logging configurations, we can use XML files.

===========================
Important Note:
 *
 * In Spring Boot, we do not need to write separate methods or
 * additional code to manually load Logging configuration files.
 *
 * Spring Boot automatically detects and loads supported Logging
 * configuration files during application startup, provided
 * they are placed in the appropriate locations and follow
 * the required naming conventions.
 *
 * Examples:
 *
 * 1. application.properties
 * 2. application.yml / application.yaml
 * 3. logback-spring.xml
 * 4. logback.xml
 * 5. log4j2-spring.xml
 *
 * Spring Boot automatically loads the appropriate Logging configuration
 * and applies the settings defined in these files.
 *
 * Note:
 * Different configuration files have their own naming conventions,
 * supported locations and loading mechanisms.
 * We must follow the required conventions for automatic loading.
 
 * ======================================================
 * spring-boot-starter-logging dependency is already included
 * inside spring-boot-starter.
 *
 * Spring Boot provides default logging using SLF4J with Logback.
 *
 * So, we can use SLF4J and Logback directly without explicitly
 * providing their dependencies in pom.xml.
 *
 * Dependency (Already included in spring-boot-starter):
 *
 * <dependency>
 *     <groupId>org.springframework.boot</groupId>
 *     <artifactId>spring-boot-starter-logging</artifactId>
 *     <version>4.2.1</version>
 *     <scope>compile</scope>
 * </dependency>
 * 
 * 
 * Because of the default logging configuration provided by Spring Boot
 * using SLF4J with Logback, we can see logging messages automatically
 * in the Editor console without explicitly configuring any logging framework.
 *
 * Spring Boot automatically displays application startup information,
 * active profile details, execution time, and other INFO-level messages.
 *
 * The default logging pattern displays:
 *
 * 1. Date and Time       : 2026-12-26T10:46:02.840+05:30
 * 2. Logging Level       : INFO
 * 3. Process ID (PID)    : 9092
 * 4. Application Name    : P20_SeeingDefaultLoggingUsingLogbackInSpringBoot
 * 5. Thread Name         : main
 * 6. Logger Name         : Application class name
 * 7. Log Message         : Starting / Started application
 *
 * Note:
 * 	By default, Spring Boot displays INFO, WARN and ERROR level messages.
 *
 */

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class P21a_ModifyingDefaultLoggingOfSpringBootUsgPropertiesFileAndStoringLogsInFile {

	public static void main(String[] args) {
		SpringApplication.run(P21a_ModifyingDefaultLoggingOfSpringBootUsgPropertiesFileAndStoringLogsInFile.class, args);
	}

}
