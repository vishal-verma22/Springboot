package Lec4B_PgrmToUse_AnnotaionBasedConfiguration_Using_Component_Annotation_beanScope_Attribute_And_Annotaion;
/*
 * PS:
 * 
 * Program to demonstrate Java Annotation using @Component annotation
 * instead of using XML configuration file or Java-based configuration class.
 *
 * We can achieve annotation-based configuration using @Component annotation.
 *
 * @Component annotation is used at class level to indicate that
 * the class should be managed by the Spring Container as a Bean.
 * 
 * Jab hum @Component annotation ka use karte hain, tab hume
 * Bean define karne ke liye alag se configuration class banane ki
 * zarurat nahi hoti.
 * Jaise Java-based configuration mein hum @Configuration aur
 * @Bean annotations ka use karke Bean define karne ke liye
 * ek alag Java configuration class banate the.
 * 
 * Hum simply us class ke upar @Component annotation laga dete hain
 * jiska object hum chahte hain ki  Spring Container khud create kare
 * aur manage kare.
 *
 * Note:
 *
 * Annotation-based configuration ka use karte time hum
 * ClassPathXmlApplicationContext ki jagah
 * AnnotationConfigApplicationContext ka use karte hain.
 *
 * We can create the program in two ways:
 *
 * 1) Agar hum AnnotationConfigApplicationContext ke constructor
 *    mein package name pass karte hain, toh Spring automatically
 *    us package ko scan karta hai, Bean Definitions register karta hai
 *    aur container ko initialize karta hai.
 *
 *    Is case mein hume separately register() aur refresh() call
 *    karne ki zarurat nahi hoti.
 *
 * 2) Agar hum constructor mein package name pass nahi karte hain,
 *    toh hum register() method ka use karke required class ko
 *    manually register kar sakte hain aur refresh() method ka use
 *    karke container ko initialize kar sakte hain.
 *
 */

//Here, we are creating the AnnotationConfigApplicationContext
//without passing any package name or class name to its constructor.


/*
 * Note:
 * 	@Component annotation mein agar hum koi custom Bean name specify
 * 	nahi karte hain, toh Spring by default class name ko Bean name
 * 	ke roop mein use karta hai.
 *
 * 	Default Bean name class ke first letter ko lowercase karke
 * 	generate hota hai.
 *
 * Example:
 *
 * 	@Component
 * 	public class StudentJavaBeanClass {
 * 	}
 *
 * 	Is case mein default Bean name hoga:
 * 	studentJavaBeanClass
 *
 * 	Lekin agar hum @Component annotation ke andar custom Bean name
 * 	specify karte hain, toh Spring wahi name Bean name ke roop mein
 * 	use karta hai.
 *
 * 	Example:
 *
 * 	@Component("studentBean")
 * 	public class StudentJavaBeanClass {}
 *
 * 	Is case mein Bean name hoga:
 * 	studentBean
 *
 */

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class P1_PrgrmToDemsteJavaAnnotaionUsingComponentAnnotaionForBeanCreationWithoutPassingPackageNameInConstructorMainApp {

	public static void main(String args[]) {

		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext();

		// Registering Bean Class
		context.register(P1_StudentJavaBeanClassUsingComponentAnnotation.class);

		// Initializing Spring Container
		context.refresh();

		// Getting Bean from Spring Container
		P1_StudentJavaBeanClassUsingComponentAnnotation std1 = context
				.getBean(P1_StudentJavaBeanClassUsingComponentAnnotation.class);

		std1.display();

		context.close();
	}
}
