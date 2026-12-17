package com.lec11B.main;


/*
 * PS:
 * Program to  creating  a basic  Spring Boot web Application using Eclipse by
 * manually providing Spring Boot dependency in pom.xml.
 */
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class P2_SpringBootBasicWebPrgmUsgEclipseAndManuallyProvidingSpringBootDependencyInPomMainApp {

	public static void main(String[] args) {
		System.out.println("SpringBoot Basic Web first prgm usg Eclipse providing manually Dependency --Started");

		SpringApplication.run(
				P2_SpringBootBasicWebPrgmUsgEclipseAndManuallyProvidingSpringBootDependencyInPomMainApp.class, args);
		System.out.println("SpringBoot first prgm --Finished");

	}

}
