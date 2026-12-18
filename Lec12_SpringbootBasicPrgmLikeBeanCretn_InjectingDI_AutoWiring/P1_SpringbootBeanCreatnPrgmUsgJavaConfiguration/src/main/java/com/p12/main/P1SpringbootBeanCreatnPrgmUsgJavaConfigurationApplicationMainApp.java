package com.p12.main;

/*
PS:
Basic  Spring Boot program to demonstrate Bean Creation using Java-Based Configuration.
Everything is same which we have done in Spring
*/
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.p12.beans.P1_StudentBeanClassForBeanCreatnUsgJavaConfigutn;
import com.p12.resource.P1_SpringConfigurationFile;

@SpringBootApplication
public class P1SpringbootBeanCreatnPrgmUsgJavaConfigurationApplicationMainApp {

	public static void main(String[] args) {
		
		SpringApplication.run(P1SpringbootBeanCreatnPrgmUsgJavaConfigurationApplicationMainApp.class, args);
		
		ApplicationContext container=new AnnotationConfigApplicationContext(P1_SpringConfigurationFile.class);

		P1_StudentBeanClassForBeanCreatnUsgJavaConfigutn stud1=(P1_StudentBeanClassForBeanCreatnUsgJavaConfigutn)container.getBean("studObj1");
		stud1.display();
	}

}
