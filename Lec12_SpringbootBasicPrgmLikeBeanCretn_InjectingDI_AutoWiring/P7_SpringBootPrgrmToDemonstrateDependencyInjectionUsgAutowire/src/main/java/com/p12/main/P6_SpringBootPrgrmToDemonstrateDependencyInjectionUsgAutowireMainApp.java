package com.p12.main;
/*
PS:

    Develop a Spring Boot program to demonstrate Dependency
    Injection using @Autowired annotation by injecting the
    Address Bean into the Student Bean through Spring Container
    using Java-Based Configuration.
*/

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.p12.main.beans.P6_StudentBeanClass;

@SpringBootApplication
public class P6_SpringBootPrgrmToDemonstrateDependencyInjectionUsgAutowireMainApp {

	public static void main(String[] args) {
	ApplicationContext container=	SpringApplication.run(P6_SpringBootPrgrmToDemonstrateDependencyInjectionUsgAutowireMainApp.class, args);
	P6_StudentBeanClass stud=(P6_StudentBeanClass)container.getBean("createStudentBean");
	stud.display();
	
	
	}

}
