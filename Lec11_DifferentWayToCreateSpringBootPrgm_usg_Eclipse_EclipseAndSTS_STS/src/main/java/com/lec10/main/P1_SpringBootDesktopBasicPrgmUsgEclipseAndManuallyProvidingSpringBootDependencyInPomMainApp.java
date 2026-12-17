package com.lec10.main;

/*
 * PS:
 * Program to  creating  a basic  Spring Boot desktop Application using Eclipse by
 * manually providing Spring Boot dependency in pom.xml.
 */
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class P1_SpringBootDesktopBasicPrgmUsgEclipseAndManuallyProvidingSpringBootDependencyInPomMainApp {

	public static void main(String args[]) {

		System.out.println("SpringBoot first prgm usg Eclipse providing manually Dependency --Started");

		SpringApplication.run(
				P1_SpringBootDesktopBasicPrgmUsgEclipseAndManuallyProvidingSpringBootDependencyInPomMainApp.class,
				args);

		System.out.println("SpringBoot first prgm --Finished");

	}
}
