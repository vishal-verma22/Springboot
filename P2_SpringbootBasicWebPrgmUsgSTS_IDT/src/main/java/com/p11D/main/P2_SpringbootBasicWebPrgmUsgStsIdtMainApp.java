package com.p11D.main;

/*
 * PS:
 * Program to   create the  basic Spring Boot  Web Application using STS IDE.
 */

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class P2_SpringbootBasicWebPrgmUsgStsIdtMainApp {

	public static void main(String[] args) {
		
		System.out.println("Springboot basic Web progrm usging STS--started");

		SpringApplication.run(P2_SpringbootBasicWebPrgmUsgStsIdtMainApp.class, args);
		
		System.out.println("Springboot basic Web progrm usging STS--finished");

	}

}
