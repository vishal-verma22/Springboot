package com.p12.main;

/*
PS:

    Develop a Spring Boot program to demonstrate Bean
    creation using XML-based configuration

NOTE:
  Xml based configuration is not recommended in springboot
*/
/*
=====================================================================

=> WORKING OF XML-BASED BEAN CREATION AND SETTER INJECTION

=====================================================================

-> Is program mein humne StudentBean class ka Bean XML
   configuration file (P5_ApplicationContext.xml) ke through
   create kiya hai.

-> Main application class ke upar @SpringBootApplication
   annotation use kiya gaya hai.

-> @ImportResource annotation ka use karke humne XML
   configuration file ko Spring Boot application mein import
   kiya hai.

-> Jab SpringApplication.run() execute hota hai, tab Spring
   Boot application start hoti hai aur Spring Container create
   hota hai.

-> @ImportResource ke through Spring XML configuration file
   ko read karta hai.

-> XML file mein <bean> tag ka use karke StudentBean class
   ka Bean define kiya gaya hai.

-> Bean ke andar <property> tag ka use karke StudentBean
   class ke variables ki values set ki gayi hain.

-> <property> tag internally corresponding setter methods
   ko call karta hai aur unke through values inject karta hai.

   Example:

   <property name="rollNo" value="6"/>

   Iske through setRollNo(6) method call hota hai.

-> Isi tarah name, branch aur div ki values bhi respective
   setter methods ke through inject hoti hain.

-> XML mein Bean ki id "studObj1" di gayi hai.

-> getBean("studObj1") ke through hum Spring Container se
   StudentBean ka object retrieve karte hain.

-> Finally, stud1.display() method call hota hai aur student
   ki details console par print hoti hain.

=> IMPORTANT:

-> Is program mein Bean creation XML configuration ke
   through hota hai.

-> Dependency Injection bhi XML ke <property> tag ke
   through setter methods ki help se hota hai.

-> Isliye is program mein @Component aur @Value annotations
   ki zarurat nahi hai.

=====================================================================
*/
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.ImportResource;

import com.p12.main.beans.P5_StudentBeanClassForBeanCreatnUsgXMLConfig;

@SpringBootApplication
@ImportResource("classpath:com/p12/main/resource/P5_ApplicationContext.xml")
public class P5_SpringBootPrgrmToCreateBeanUsgComponentAndXMLBasedConfigMainApp {

	public static void main(String[] args) {

		ApplicationContext container = SpringApplication
				.run(P5_SpringBootPrgrmToCreateBeanUsgComponentAndXMLBasedConfigMainApp.class, args);

		P5_StudentBeanClassForBeanCreatnUsgXMLConfig stud1 = (P5_StudentBeanClassForBeanCreatnUsgXMLConfig) container
				.getBean("studObj1");

		stud1.display();

	}

}
