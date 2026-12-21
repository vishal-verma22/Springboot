package com.p12.main;

/*
PS:

    Develop a Spring Boot program to demonstrate Manual
    Dependency Injection by creating Address and Student
    objects using Java-Based Configuration and injecting
    the Address object into the Student object manually.
*/

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.p12.main.beans.P6_StudentBeanClass;

@SpringBootApplication
public class P6_SpringBootPrgrmToDemonstrateManualDependencyInjectionApplicationMainApp {

	public static void main(String[] args) {
	ApplicationContext container=	SpringApplication.run(P6_SpringBootPrgrmToDemonstrateManualDependencyInjectionApplicationMainApp.class, args);
	P6_StudentBeanClass stud=(P6_StudentBeanClass)container.getBean("createStudentBean");
	stud.display();
	
	
	}

}
