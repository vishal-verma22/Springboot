package com.p12.main;

/*
PS:
Develop a Spring Boot program to demonstrate Bean Creation using 
Java-Based Configuration by following the default Spring Boot package structure convention.
*/
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;

import com.p12.main.beans.P2_StudentBeanClassForBeanCreatnUsgJavaConfigutn;

@SpringBootApplication
public class P2_SpringbootBeanCreatnPrgmUsgJavaConfigurationByFollowingSpringBootPackageStructreConventionApplicationMainApp {

	public static void main(String[] args) {
		ApplicationContext container = SpringApplication.run(
				P2_SpringbootBeanCreatnPrgmUsgJavaConfigurationByFollowingSpringBootPackageStructreConventionApplicationMainApp.class,
				args);
		
		
		P2_StudentBeanClassForBeanCreatnUsgJavaConfigutn std1 = (P2_StudentBeanClassForBeanCreatnUsgJavaConfigutn) container
				.getBean("studObj1");
		std1.display();
	}

}
