package com.p20.main;
/*

 * PS:
 * To understand how to modify the default logging configuration
 * provided by Spring Boot using the application.properties file,
 * including changing logging levels for specific packages and
 * customizing the console logging pattern.

Note:
 application.properties file is already provided by Spring Boot
 in the src/main/resources folder.
 We do not need to create it manually if it already exists.
 We just need to modify the existing file as required.
 	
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
public class P21_ModifyingDefaultLoggingOfSpringBootUsgPropertiesFileMainApp {

	public static void main(String[] args) {
		SpringApplication.run(P21_ModifyingDefaultLoggingOfSpringBootUsgPropertiesFileMainApp.class, args);
	}

}
