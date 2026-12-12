package Lec7_DependencyInjection_usg_Constructor_SetterMethod_in_Xml;
/*
 * PS:
 * Program to demonstrate Circular Dependency Injection
 * using Setter-based Dependency Injection with the <property> tag
 * in an XML configuration file.
 *
 * ===========================================================
 *
 * NOTE:
 *
 * 1. Circular Dependency tab occur hoti hai jab ek class doosri
 *    class par depend karti hai aur doosri class bhi pehli
 *    class par depend karti hai.
 *
 * 2. Is program mein Car class Engine class par depend karti hai
 *    aur Engine class Car class par depend karti hai.
 *
 * 3. XML configuration file mein <property> tag ke andar
 *    ref attribute ka use karke dono beans ke references
 *    ek doosre mein inject kiye hain.
 
 NOTE:
 * 4. Circular Dependency Injection cannot be achieved through 
 *   through Constructor
 *
 *    Reason:
 *    Jab Car class ke constructor mein Engine object inject
 *    karna hota hai aur Engine class ke constructor mein Car
 *    object inject karna hota hai, tab Spring Container ko
 *    dono beans create karne ke liye ek doosre ke objects ki
 *    requirement hoti hai.
 *
 *    Is situation mein Car bean, Engine bean ka wait karti hai
 *    aur Engine bean, Car bean ka wait karti hai.
 *
 *    Isliye dono beans ek doosre par depend karte rehte hain
 *    aur Spring Container beans ko initialize nahi kar pata.
 *
 *    As a result, Spring BeanCurrentlyInCreationException
 *    throw karta hai.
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
 * 3. XML file mein defined Car aur Engine beans ko Spring
 *    Container automatically create aur manage karta hai.
 *
 * 4. carObj bean ke andar <property> tag aur ref attribute
 *    ka use karke engineObj bean ka reference inject kiya hai.
 *
 * 5. Similarly, engineObj bean ke andar <property> tag aur
 *    ref attribute ka use karke carObj bean ka reference
 *    inject kiya hai.
 *
 * 6. Is tarah Car aur Engine beans ek doosre par depend
 *    karte hain, jisse Circular Dependency achieve hoti hai.
 *
 * 7. container.getBean("carObj", P5_CarJavaBeanClassForCircularDI.class)
 *    ka use karke Spring Container se Car bean retrieve kiya hai.
 *
 * 8. car.getEngine() method call karke Car class se Engine
 *    bean ka reference retrieve aur print kiya hai.
 *
 * 9. Similarly, container.getBean("engineObj",
 *    P5_EngineJavaBeanClassForCircularDI.class) ka use karke
 *    Engine bean retrieve kiya hai.
 *
 * 10. engine.getCarDetails() method call karke Engine class
 *     se Car bean ka reference retrieve aur print kiya hai.
 */

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class P5_PrgrmToDemsteCircularDIUsgSetterMethodWithPropertyTagInXmlMainApp {
	
	public static void main(String args[]) {
		
		ApplicationContext container=new ClassPathXmlApplicationContext("Lec7_DependencyInjection_usg_Constructor_SetterMethod_in_Xml/P5_CircularDependcnyInjectnXmlConfigurtnFileUsgSetterMethodWithPropertyTag.xml");
		
		
		P5_CarJavaBeanClassForCircularDI car	=container.getBean("carObj",P5_CarJavaBeanClassForCircularDI.class);
		System.out.println(car.getEngine());
		
		System.out.println("===============================================");
		

		P5_EngineJavaBeanClassForCircularDI engine	=container.getBean("engineObj",P5_EngineJavaBeanClassForCircularDI.class);
		System.out.println(engine.getCarDetails());
	}

}
