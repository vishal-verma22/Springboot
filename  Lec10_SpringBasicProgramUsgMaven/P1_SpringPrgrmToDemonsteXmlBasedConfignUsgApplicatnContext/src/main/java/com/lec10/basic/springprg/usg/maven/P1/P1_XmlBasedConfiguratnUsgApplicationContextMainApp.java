package com.lec10.basic.springprg.usg.maven.P1;

/*
* PS:
*  Program to demonstrate XML-based configuration
* using ApplicationContext in Spring Framework.
*
*/

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.lec10.basic.springprg.usg.beans.P1.P1_StudentBeanForXmlBasedConfigurtnUsgApplictnContext;

public class P1_XmlBasedConfiguratnUsgApplicationContextMainApp {

	public static void main(String[] args) {


		ApplicationContext container=new ClassPathXmlApplicationContext("/com/lec10/Resources/ApplicationContext.xml");
		P1_StudentBeanForXmlBasedConfigurtnUsgApplictnContext studObj1=container.getBean("studObj1",P1_StudentBeanForXmlBasedConfigurtnUsgApplictnContext.class);
	studObj1.display();
	
	}

}
