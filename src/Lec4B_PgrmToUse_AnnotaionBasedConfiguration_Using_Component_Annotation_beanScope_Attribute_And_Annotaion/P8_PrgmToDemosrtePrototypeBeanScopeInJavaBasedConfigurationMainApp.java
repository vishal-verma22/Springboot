package Lec4B_PgrmToUse_AnnotaionBasedConfiguration_Using_Component_Annotation_beanScope_Attribute_And_Annotaion;
/*
 * This program demonstrates Prototype Bean Scope using Java-Based Configuration.
NOTE:
 * Here, we are using the same Java Bean class that was used
 * in P5_StudentJavaBeanClass.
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
 * 2. Meaning of Prototype:
 *============================================================
 *
 * Prototype ka meaning hota hai har baar ek naya object.
 *
 *============================================================
 * 3. Prototype Scope using Java-Based Configuration:
 *============================================================
 *
 * In Prototype Scope:
 * Spring Container creates a new object every time we request
 * the same Bean using getBean().
 *
 * Here, we are requesting the same Bean three times:
 * std1, std2 and std3.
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
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class P8_PrgmToDemosrtePrototypeBeanScopeInJavaBasedConfigurationMainApp {

	public static void main(String[] args) {

		ApplicationContext container = new AnnotationConfigApplicationContext(P8_PrototypeBeanScopeInJavaBasedConfiguration.class);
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
