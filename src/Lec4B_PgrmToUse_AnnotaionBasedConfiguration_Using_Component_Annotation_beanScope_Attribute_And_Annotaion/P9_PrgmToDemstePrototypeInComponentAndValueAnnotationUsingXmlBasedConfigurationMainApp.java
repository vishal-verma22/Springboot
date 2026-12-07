package Lec4B_PgrmToUse_AnnotaionBasedConfiguration_Using_Component_Annotation_beanScope_Attribute_And_Annotaion;
/*
 * This program demonstrates Prototype Bean Scope using Java Annotations
 * (@Component, @Value, @Scope) with XML-Based Configuration
 * (context:component-scan).
 *
 *============================================================
 * 1. Meaning of Prototype:
 *============================================================
 *
 * Prototype ka meaning hota hai har baar ek naya object.
 *
 *============================================================
 * 2. Prototype Scope using Java Annotations + XML Configuration:
 *============================================================
 *
 * Is approach mein hum Java Annotations ke saath XML Configuration
 * file ka use karte hain.
 *
 * - Java Bean class par @Component annotation use karte hain.
 *   Ye class ko Spring-managed Bean ke roop mein register karne
 *   ke liye mark karta hai.
 *
 * - @Value annotation ka use karke hum Bean ke properties mein
 *   values inject kar sakte hain.
 *
 * - @Scope("prototype") annotation ka use Bean ka scope
 *   Prototype define karne ke liye karte hain.
 *
 * - XML Configuration file mein <context:component-scan> tag ka
 *   use karke required package ko scan karwate hain.
 *
 * - Spring us package mein eligible @Component annotated classes
 *   ko automatically identify karke unke Beans register karta hai.
 *
 * - XML Configuration file ko load karne ke liye
 *   ClassPathXmlApplicationContext ka use karte hain.
 *
 *============================================================
 * 3. Prototype Scope:
 *============================================================
 *
 * In Prototype Scope:
 * Spring Container creates a new object every time we request
 * the same Bean using getBean().
 *
 * Here, we are requesting the same Bean three times:
 * std, std2 and std3.
 *
 * Spring creates three different objects for these three requests.
 *
 * By printing their object references, we can observe that
 * all three references point to different objects.
 *
 * Hence, Prototype Scope creates a new object every time
 * the Bean is requested from the container.
 *
 *============================================================
 */

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class P9_PrgmToDemstePrototypeInComponentAndValueAnnotationUsingXmlBasedConfigurationMainApp {

	public static void main(String[] args) {

		ApplicationContext context = new ClassPathXmlApplicationContext(
				"Lec4B_PgrmToUse_AnnotaionBasedConfiguration_Using_Component_Annotation_beanScope_Attribute_And_Annotaion/P9_StudentPrototypeScopeComponentScanConfiguration.xml");

		P9_StudentJavaBeanClassPrototypeScopeUsingComponentAndValueAnnotationWithXmlConfiguration std = (P9_StudentJavaBeanClassPrototypeScopeUsingComponentAndValueAnnotationWithXmlConfiguration) context
				.getBean("p9_StudentJavaBeanClassPrototypeScopeUsingComponentAndValueAnnotationWithXmlConfiguration");
		// std.display();

		P9_StudentJavaBeanClassPrototypeScopeUsingComponentAndValueAnnotationWithXmlConfiguration std2 = (P9_StudentJavaBeanClassPrototypeScopeUsingComponentAndValueAnnotationWithXmlConfiguration) context
				.getBean("p9_StudentJavaBeanClassPrototypeScopeUsingComponentAndValueAnnotationWithXmlConfiguration");
		
		P9_StudentJavaBeanClassPrototypeScopeUsingComponentAndValueAnnotationWithXmlConfiguration std3 = (P9_StudentJavaBeanClassPrototypeScopeUsingComponentAndValueAnnotationWithXmlConfiguration) context
				.getBean("p9_StudentJavaBeanClassPrototypeScopeUsingComponentAndValueAnnotationWithXmlConfiguration");
	
	System.out.println(std);
	System.out.println(std2);
	System.out.println(std3);

	}
}
