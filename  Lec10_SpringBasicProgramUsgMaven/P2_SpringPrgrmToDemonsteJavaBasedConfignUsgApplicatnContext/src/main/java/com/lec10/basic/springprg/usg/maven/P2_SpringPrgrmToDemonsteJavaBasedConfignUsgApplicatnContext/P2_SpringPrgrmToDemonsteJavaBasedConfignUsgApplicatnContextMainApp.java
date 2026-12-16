package com.lec10.basic.springprg.usg.maven.P2_SpringPrgrmToDemonsteJavaBasedConfignUsgApplicatnContext;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.lec10.Resource.P2_SpringJavaBasedConfiguratnFile;
import com.lec10.basic.springprg.usg.java.beans.P2_StudentBeanForJavaBasedConfiguratnUsgApplicatnContext;

/*
*
* PS:
*
* Program to demonstrate Java-based configuration
* using AnnotationConfigApplicationContext in Spring Framework.
*
*/

public class P2_SpringPrgrmToDemonsteJavaBasedConfignUsgApplicatnContextMainApp {
	
	public static void main(String args[]) {
		
		ApplicationContext container=new AnnotationConfigApplicationContext(P2_SpringJavaBasedConfiguratnFile.class);
	
		P2_StudentBeanForJavaBasedConfiguratnUsgApplicatnContext studObj=container.getBean("studObj1",P2_StudentBeanForJavaBasedConfiguratnUsgApplicatnContext.class);
	
		studObj.display();
	}

}
