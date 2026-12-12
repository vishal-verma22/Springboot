package Lec7_DependencyInjection_usg_Constructor_SetterMethod_in_Xml;
/*
Java-based Configuration class to create and configure
beans using @Configuration and @Bean annotations.
*/

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class P7_JavaConfigurationFileForDIUsgConstructor {

	

	@Bean("engineObj")
	public P3_EngineJavaBeanClassForDI engineObjectCreatn() {

		P3_EngineJavaBeanClassForDI engine = new P3_EngineJavaBeanClassForDI("200","Full back power",5000);
	
		return engine;
	}

	@Bean("carObj")

	public P3_CarJavaBeanClassForDI carObjectCreatn() {

		P3_CarJavaBeanClassForDI car = new P3_CarJavaBeanClassForDI("Bolero",2536,"Grey",engineObjectCreatn());
		
		return car;
	}

}
