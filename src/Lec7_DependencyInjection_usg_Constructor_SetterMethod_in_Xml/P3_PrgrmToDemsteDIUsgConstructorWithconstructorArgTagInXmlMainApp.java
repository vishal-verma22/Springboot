package Lec7_DependencyInjection_usg_Constructor_SetterMethod_in_Xml;
/*
 * PS:
 * Program to demonstrate Setter-based Dependency Injection
 * using the <property> tag in an XML configuration file.
 ===========================================================
 NOTE:
 * XML configuration file mein <property. tag ke andar ref attribute ka use karke
 * ek bean ka reference doosre bean mein inject kiya hai, normal value attribute se 
 * inject nhi hota hai bean.
 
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
 * 4. container.getBean("carObj", P2_CarJavaBeanClassForDi.class)
 *    ka use karke Spring Container se carObj bean retrieve kiya hai.
 *
 * 5. carObj bean ke andar Engine dependency already inject ho chuki hai,
 *    kyunki XML file mein engine property ko engineObj bean ke saath
 *    ref attribute ke through connect kiya hai.
 *
 * 6. Finally, car.display() method call karke Car aur Engine
 *    ki details print ki hain.
 */
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class P3_PrgrmToDemsteDIUsgConstructorWithconstructorArgTagInXmlMainApp {
	
	public static void main(String args[]) {
		
		ApplicationContext container=new ClassPathXmlApplicationContext("Lec7_DependencyInjection_usg_Constructor_SetterMethod_in_Xml/P3_DependcnyInjectnXmlConfigurtnFileUsgConstructorWithConstructorArgsTag.xml");
		
		
		P3_CarJavaBeanClassForDI car	=container.getBean("carObj",P3_CarJavaBeanClassForDI.class);
		car.display();
	}

}
