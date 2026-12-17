package com.lec11c.main;

/*
*
* PS:-
*
* Program to create a basic Spring Boot Desktop application
* using Eclipse IDE with Spring Tool Suite (STS),
* which automatically adds the required dependencies
* to the pom.xml file, so we do not need to manually
* copy and paste dependencies.
*
* ================================================================================================
*
*/

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class P1_SpringbootBasicDesktopPrgmUsgEclipseWithStsApplicationMainApp {

	public static void main(String[] args) {
		
		System.out.println("SpringBoot basic Desktop prgm using Eclipse with STS---started");
		SpringApplication.run(P1_SpringbootBasicDesktopPrgmUsgEclipseWithStsApplicationMainApp.class, args);

		System.out.println("SpringBoot basic Desktop prgm using Eclipse with STS---finished");

	}

}
