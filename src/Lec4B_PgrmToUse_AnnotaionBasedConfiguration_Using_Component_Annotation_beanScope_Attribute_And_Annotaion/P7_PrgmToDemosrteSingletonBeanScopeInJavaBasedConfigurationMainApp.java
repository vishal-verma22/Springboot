package Lec4B_PgrmToUse_AnnotaionBasedConfiguration_Using_Component_Annotation_beanScope_Attribute_And_Annotaion;
/*
 * This program demonstrates Singleton Bean Scope using Java-Based Configuration.
 *
 *============================================================
 * 1. Meaning of Scope:
 *============================================================
 *
 * Scope ka general meaning hota hai range, limit ya extent,
 * yani koi cheez kahan tak applicable hai ya available hai.
 *
 * Lekin Java Spring mein Bean Scope ka meaning sirf visibility
 * nahi hota.
 *
 * Bean Scope define karta hai:
 *
 * 1. Bean ka object kitni baar create hoga.
 * 2. Bean ka object kitne time tak Spring Container mein
 *    available rahega.
 * 3. Bean ka object kis tarah reuse ya provide kiya jayega.
 *
 * Examples:
 *
 *    Singleton Scope:
 *    Ek Spring Container mein ek Bean ka sirf ek object
 *    create hota hai.
 *
 *    Prototype Scope:
 *    Jab bhi Bean request karte hain, Spring ek naya object
 *    create karta hai.
 *
 *============================================================
 * 2. Meaning of Singleton:
 *============================================================
 *
 * Singleton ka meaning hota hai Single Object (Ek hi Object).
 *
 * Ek Spring Container ke andar kisi Bean class ka sirf ek hi
 * object create hota hai, aur jab bhi hum us Bean ko multiple
 * times request karte hain, Spring wahi same object return karta hai.
 *
 *============================================================
 * 3. Singleton Scope using Java-Based Configuration:
 *============================================================
 *
 * In Singleton Scope:
 * Spring Container creates only one object of a Bean per container.
 *
 * Whenever we request the same Bean multiple times using getBean(),
 * Spring returns the same object reference instead of creating
 * a new object every time.
 *
 * Here, we are requesting the same Bean three times:
 * std1, std2 and std3.
 *
 * By printing their object references, we can observe that
 * all three references point to the same object.
 *
 * Hence, Singleton Scope creates one object and shares the
 * same object whenever it is requested from the container.
 *
 *============================================================
 */

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class P7_PrgmToDemosrteSingletonBeanScopeInJavaBasedConfigurationMainApp {

	public static void main(String[] args) {

		ApplicationContext container = new AnnotationConfigApplicationContext(P7_SingletonBeanScopeInJavaBasedConfiguration.class);
		P5_StudentJavaBeanClass std1 = (P5_StudentJavaBeanClass) container.getBean("studObj1");
		std1.display();
		P5_StudentJavaBeanClass std2 = (P5_StudentJavaBeanClass) container.getBean("studObj1");
		P5_StudentJavaBeanClass std3 = (P5_StudentJavaBeanClass) container.getBean("studObj1");

		// here we can see that every over id is same means object is created onces and
		// its sahare again when someie is taking it in single ton
		System.out.println(std1);
		System.out.println(std2);
		System.out.println(std3);
		

	}

}
