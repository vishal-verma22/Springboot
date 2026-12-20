package com.p12.main;

/*
PS:

    Develop a Spring Boot program to demonstrate Bean
    creation using @Component and @SpringBootApplication
    annotations.
*/

/*
=====================================================================

=> WORKING OF @SpringBootApplication USING DEFAULT PACKAGE SCANNING

=====================================================================

-> Is program mein humne MainApplication class ke upar
   @SpringBootApplication annotation use kiya hai.

-> @SpringBootApplication ke andar internally @ComponentScan
   annotation bhi present hota hai.

-> Humne @ComponentScan mein koi bhi package name specify
   nahi kiya hai.

-> Isliye Spring Boot automatically MainApplication class
   ke package ko base package maan leta hai.

-> Spring Boot following packages ko scan karega:

   1. Jis package mein MainApplication class present hai.
   2. Us package ke andar present saare subpackages.

-> Scanning ke time Spring @Component aur other supported
   stereotype annotations wali classes ko identify karta hai.

-> Jab Spring ko StudentBean class milti hai @Component Annotation ke sath, toh uska object
   create karke Spring Container mein Bean ke roop mein
   register kar deta hai.

=> IMPORTANT:

-> Agar MainApplication class com.p1.main package mein hai,
   toh default component scanning com.p1.main se start hogi.

-> Iske andar present saare subpackages bhi automatically
   scan honge.

-> Lekin com.p1.beans jaise sibling packages default scanning
   mein cover nahi honge.

=====================================================================
*/
 
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.p12.main.beans.P3_StudentBeanClassForBeanCreatnUsgComponentAnnotn;

@SpringBootApplication
public class P3_SpringBootPrgrmToCreateBeanUsgComponentAndSpringBootAnnotnUsingDefaultPackageApplicationMainApp {

	public static void main(String[] args) {
	ApplicationContext container=	SpringApplication.run(P3_SpringBootPrgrmToCreateBeanUsgComponentAndSpringBootAnnotnUsingDefaultPackageApplicationMainApp.class, args);
	P3_StudentBeanClassForBeanCreatnUsgComponentAnnotn stud1=	(P3_StudentBeanClassForBeanCreatnUsgComponentAnnotn)container.getBean("studObj1");
	stud1.display();
	
	}

}
