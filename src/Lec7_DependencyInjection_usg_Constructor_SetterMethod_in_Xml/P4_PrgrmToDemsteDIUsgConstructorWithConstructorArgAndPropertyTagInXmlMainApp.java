package Lec7_DependencyInjection_usg_Constructor_SetterMethod_in_Xml;
/*
 * PS:
 * Program to demonstrate Constructor-based Dependency Injection
 * using a combination of <constructor-arg> and <property> tags
 * in an XML configuration file.
 *
 * ===========================================================
 *
 * NOTE:
 * XML configuration file mein <constructor-arg> aur <property>
 * dono tags ko combine karke bhi configuration perform kar sakte hain.
 *
 * Lekin ek hi bean configuration mein dono tags ko mix karna
 * possible hone ke bawajood generally recommended nahi hai.
 *
 * ===========================================================
 *
 * Working:
 *
 * 1. ApplicationContext container ka object create kiya hai,
 *    jo XML configuration file ko load karta hai.
 *
 * 2. ClassPathXmlApplicationContext ka use karke Spring
 *    IoC Container initialize kiya hai.
 *
 * 3. XML file mein defined beans ko Spring Container
 *    automatically create aur manage karta hai.
 *
 * 4. carObj bean create karte waqt <constructor-arg> tag ka
 *    use karke Car class ke constructor mein values aur
 *    Engine bean ka reference inject kiya hai.
 *
 * 5. engineObj bean create karte waqt <property> tag ka
 *    use karke Engine class ke instance variables initialize
 *    kiye hain.
 *
 * 6. Is tarah XML configuration file mein dono tags ka
 *    combination use karke Dependency Injection aur
 *    property configuration perform kiya hai.
 *
 * 7. Finally, container.getBean("carObj", P4_CarJavaBeanClassForDI.class)
 *    ka use karke Car bean retrieve kiya hai.
 *
 * 8. Finally, car.display() method call karke Car aur Engine
 *    ki details print ki hain.
 */

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class P4_PrgrmToDemsteDIUsgConstructorWithConstructorArgAndPropertyTagInXmlMainApp {
	
	public static void main(String args[]) {
		
		ApplicationContext container=new ClassPathXmlApplicationContext("Lec7_DependencyInjection_usg_Constructor_SetterMethod_in_Xml/P4_XmlConfigurationUsingPropertyTagAndConstructorArgsTag.xml");
		
		
		P4_CarJavaBeanClassForDI car	=container.getBean("carObj",P4_CarJavaBeanClassForDI.class);
		car.display();
	}

}
