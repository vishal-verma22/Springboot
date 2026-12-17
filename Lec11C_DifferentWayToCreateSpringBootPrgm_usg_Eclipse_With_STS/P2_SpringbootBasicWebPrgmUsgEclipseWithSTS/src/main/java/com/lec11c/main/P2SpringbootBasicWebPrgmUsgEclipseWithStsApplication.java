package com.lec11c.main;

/*
*
* PS:-
*
* Program to create a basic Spring Boot Web application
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
public class P2SpringbootBasicWebPrgmUsgEclipseWithStsApplication {

	public static void main(String[] args) {
		
		System.out.println("SpringBoot basic Web prgm using Eclipse with STS---started");

		SpringApplication.run(P2SpringbootBasicWebPrgmUsgEclipseWithStsApplication.class, args);
		
		System.out.println("SpringBoot basic Web prgm using Eclipse with STS---Finished");

	}

}
