package com.lec10.Resource;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.lec10.basic.springprg.usg.java.beans.P2_StudentBeanForJavaBasedConfiguratnUsgApplicatnContext;

@Configuration
public class P2_SpringJavaBasedConfiguratnFile {

	@Bean("studObj1")

	public P2_StudentBeanForJavaBasedConfiguratnUsgApplicatnContext createStudObj1() {

		P2_StudentBeanForJavaBasedConfiguratnUsgApplicatnContext stud1 = new P2_StudentBeanForJavaBasedConfiguratnUsgApplicatnContext();

		stud1.setBranch("computer");
		stud1.setName("ravi singh");
		stud1.setRollNo(2);
		return stud1;
	}

}
