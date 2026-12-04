package Lec3_Id_And_Name_Component_And_ConfigurationUsg_JavaClass;

/*
 *=>Its Java Based Resource configuration class
 * 
 */

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class P6_JavaClassBasedResourceConfiguration {

	
	// object -1
	@Bean
	public P6_UsgJavaClassBasedResourceConfigurationInsteadOfXmlBasedConfiguration creatingStudObj1() {

		P6_UsgJavaClassBasedResourceConfigurationInsteadOfXmlBasedConfiguration stud1 = new P6_UsgJavaClassBasedResourceConfigurationInsteadOfXmlBasedConfiguration();

		stud1.setName("rohan");
		stud1.setBranch("DS");
		stud1.setRollno(45);
		
		return stud1;

	}
	
	// object -2
	@Bean(name="studObj2")
	public P6_UsgJavaClassBasedResourceConfigurationInsteadOfXmlBasedConfiguration creatingStudObj2() {

		P6_UsgJavaClassBasedResourceConfigurationInsteadOfXmlBasedConfiguration stud2 = new P6_UsgJavaClassBasedResourceConfigurationInsteadOfXmlBasedConfiguration();

		stud2.setName("vishal");
		stud2.setBranch("Aiml");
		stud2.setRollno(365);
		
		return stud2;

	}

}
