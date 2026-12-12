package Lec7_DependencyInjection_usg_Constructor_SetterMethod_in_Xml;
/*
 * NOTE:
 * => For Java Bean classes, we used P3, i.e.
 *    P3_CarJavaBeanClassForDI
 *    P3_EngineJavaBeanClassForDI
 *
 * => Constructor-based Dependency Injection is implemented
 *    using Java-based Configuration with @Configuration
 *    and @Bean annotations.
 */

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class P7_PrgrmToDemsteDIUsgConstructorInJavaConfigurnFileMainApp {
	
	public static void main(String args[]) {
		
		ApplicationContext container=new AnnotationConfigApplicationContext(P7_JavaConfigurationFileForDIUsgConstructor.class);
		
		P3_CarJavaBeanClassForDI car	=container.getBean("carObj",P3_CarJavaBeanClassForDI.class);
		car.display();
	}

}
