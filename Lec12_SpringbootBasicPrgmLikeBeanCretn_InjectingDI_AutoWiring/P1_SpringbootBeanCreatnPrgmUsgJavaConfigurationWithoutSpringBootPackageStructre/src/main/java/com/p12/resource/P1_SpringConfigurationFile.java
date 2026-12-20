package com.p12.resource;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.p12.beans.P1_StudentBeanClassForBeanCreatnUsgJavaConfigutn;

@Configuration
public class P1_SpringConfigurationFile {
	
	  @Bean("studObj1")
	    public P1_StudentBeanClassForBeanCreatnUsgJavaConfigutn creatingStudObj1() {

	        // Student class ka object create kar rahe hain
	        P1_StudentBeanClassForBeanCreatnUsgJavaConfigutn stud =
	                new P1_StudentBeanClassForBeanCreatnUsgJavaConfigutn();

	        // Setter methods ke through values inject kar rahe hain
	        stud.setBranch("computer");
	        stud.setDiv("B");
	        stud.setName("Vishal verma");
	        stud.setRollno(66);

	        // Student object return kar rahe hain
	        return stud;
	    }

}
