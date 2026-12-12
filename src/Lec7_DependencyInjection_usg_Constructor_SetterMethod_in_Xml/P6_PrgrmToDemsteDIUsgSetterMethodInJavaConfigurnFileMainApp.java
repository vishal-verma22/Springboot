package Lec7_DependencyInjection_usg_Constructor_SetterMethod_in_Xml;
/*NOTE 
 * =>For java bean class we used P2 i.e P2_CarJavaBeanClassForDi, 
 * 									    P2_EngineJavaBeanClassForDi
 * 
 * PS:
 * Program to demonstrate Setter-based Dependency Injection
 * using Java-based Configuration with @Configuration
 * and @Bean annotations.
 *
 * ===========================================================
 *
 * NOTE:
 *
 * 1. Java-based configuration mein @Configuration annotation
 *    ka use karke configuration class define karte hain.
 *
 * 2. @Bean annotation ka use karke Spring Container mein
 *    beans create aur register karte hain.
 *
 * 3. Setter method ka use karke ek bean ka reference doosre
 *    bean mein inject kar sakte hain.
 *
 * ===========================================================
 *
 * Working:
 *
 * 1. AnnotationConfigApplicationContext ka object create
 *    kiya hai, jo Java-based configuration class ko load karta hai.
 *
 * 2. P6_JavaConfigurationFileForDIUsgSetterMethod.class ko
 *    pass karke Spring IoC Container initialize kiya hai.
 *
 * 3. Java configuration class mein @Configuration annotation
 *    use karke configuration class define ki hai.
 *
 * 4. @Bean annotation ka use karke engineObj aur carObj
 *    beans Spring Container mein create aur register kiye hain.
 *
 * 5. carObj bean create karte waqt car.setEngine() setter
 *    method ka use karke engineObj bean ka reference inject
 *    kiya hai.
 *
 * 6. container.getBean("carObj", P2_CarJavaBeanClassForDi.class)
 *    ka use karke Spring Container se carObj bean retrieve kiya hai.
 *
 * 7. Finally, car.display() method call karke Car aur Engine
 *    ki details print ki hain.
 */


import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class P6_PrgrmToDemsteDIUsgSetterMethodInJavaConfigurnFileMainApp {
	
	public static void main(String args[]) {
		
		ApplicationContext container=new AnnotationConfigApplicationContext(P6_JavaConfigurationFileForDIUsgSetterMethod.class);
		
		P2_CarJavaBeanClassForDi car	=container.getBean("carObj",P2_CarJavaBeanClassForDi.class);
		car.display();
	}

}
