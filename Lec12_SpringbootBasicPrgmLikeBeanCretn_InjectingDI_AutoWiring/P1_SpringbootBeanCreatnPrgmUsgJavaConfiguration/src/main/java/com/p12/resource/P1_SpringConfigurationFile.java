package com.p12.resource;

// java configuration file

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.p12.beans.P1_StudentBeanClassForBeanCreatnUsgJavaConfigutn;

@Configuration

public class P1_SpringConfigurationFile {

	@Bean("studObj1")
	public P1_StudentBeanClassForBeanCreatnUsgJavaConfigutn creatingStudObj1() {

		P1_StudentBeanClassForBeanCreatnUsgJavaConfigutn stud1 = new P1_StudentBeanClassForBeanCreatnUsgJavaConfigutn();
		stud1.setBranch("computer");
		stud1.setDiv("B");
		stud1.setName("Vishal verma");
		stud1.setRollno(66);

		return stud1;
	}

}
