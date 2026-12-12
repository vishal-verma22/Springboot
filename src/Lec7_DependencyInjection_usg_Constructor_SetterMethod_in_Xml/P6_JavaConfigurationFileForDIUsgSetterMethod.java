package Lec7_DependencyInjection_usg_Constructor_SetterMethod_in_Xml;

import org.springframework.context.annotation.Bean;
/*
	Java-based Configuration class to create and configure
	beans using @Configuration and @Bean annotations.
*/
import org.springframework.context.annotation.Configuration;

@Configuration
public class P6_JavaConfigurationFileForDIUsgSetterMethod {

	@Bean("engineObj")
	public P2_EngineJavaBeanClassForDI engineObjectCreatn() {

		P2_EngineJavaBeanClassForDI engine = new P2_EngineJavaBeanClassForDI();
		engine.setEngineBackup("Full back power");
		engine.setEngineCost(2014);
		engine.setEngineNo("20");
		return engine;
	}

	@Bean("carObj")

	public P2_CarJavaBeanClassForDi carObjectCreatn() {

		P2_CarJavaBeanClassForDi car = new P2_CarJavaBeanClassForDi();
		car.setCarName("thar");
		car.setColor("black");
		car.setModelNo(235);
		car.setEngine(engineObjectCreatn());
		return car;
	}

}
