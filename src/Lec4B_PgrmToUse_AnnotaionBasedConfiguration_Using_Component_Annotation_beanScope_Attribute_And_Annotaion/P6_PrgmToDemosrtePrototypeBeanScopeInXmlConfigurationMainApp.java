package Lec4B_PgrmToUse_AnnotaionBasedConfiguration_Using_Component_Annotation_beanScope_Attribute_And_Annotaion;
/*
 * NOTE:
 * Here, we are using the same Java Bean class that was used
 * in P5_StudentJavaBeanClass.
 *
 * This program demonstrates Prototype Bean Scope using XML Configuration.
 *
 *============================================================
 * 1. Meaning of Prototype:
 *============================================================
 *
 * Prototype ka meaning hota hai jab bhi hum Bean ko request
 * karte hain, Spring har baar ek naya object create karta hai.
 *
 *============================================================
 * 2. Prototype Bean Scope:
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
 * Hence, all three references point to different objects.
 *
 *============================================================
 */
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class P6_PrgmToDemosrtePrototypeBeanScopeInXmlConfigurationMainApp {

	public static void main(String[] args) {

		ApplicationContext container = new ClassPathXmlApplicationContext(
				"Lec4B_PgrmToUse_AnnotaionBasedConfiguration_Using_Component_Annotation_beanScope_Attribute_And_Annotaion/P6_PrototypeBeanScopeXmlConfiguration.xml");
		P5_StudentJavaBeanClass std1 = (P5_StudentJavaBeanClass) container.getBean("studObj1");
		std1.display();
		P5_StudentJavaBeanClass std2 = (P5_StudentJavaBeanClass) container.getBean("studObj1");
		P5_StudentJavaBeanClass std3 = (P5_StudentJavaBeanClass) container.getBean("studObj1");

		// here we can see that every over id is same means object is created onces and its sahare again when someie is taking it in single ton
		System.out.println(std1);
		System.out.println(std2);
		System.out.println(std3);

		
	}

}
