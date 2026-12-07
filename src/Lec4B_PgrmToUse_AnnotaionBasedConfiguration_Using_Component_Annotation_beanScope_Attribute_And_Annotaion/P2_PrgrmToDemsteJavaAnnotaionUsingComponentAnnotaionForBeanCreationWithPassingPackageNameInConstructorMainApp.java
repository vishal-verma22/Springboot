package Lec4B_PgrmToUse_AnnotaionBasedConfiguration_Using_Component_Annotation_beanScope_Attribute_And_Annotaion;
/*
 * PS:
 *=========================================================================
 * Program to demonstrate Java Annotation using @Component annotation
 * with custom Bean name by passing Java Bean class in the constructor
 * of AnnotationConfigApplicationContext.
 *=========================================================================

 * For this, we only require 2 Java classes:
 *
 * 1) Main class
 * 2) Java Bean class in which @Component annotation is used.
 *
 * In this program, we are using the second way of creating
 * AnnotationConfigApplicationContext.
 *
 * Second Way:
 *
 * Is way mein hum AnnotationConfigApplicationContext ke constructor
 * mein directly required Java Bean class pass karte hain.
 *
 * Yahan hum package name pass nahi kar rahe hain, balki Java Bean class
 * pass kar rahe hain jisme @Component annotation laga hua hai.
 *
 * Jab hum Java Bean class ko constructor mein pass karte hain,
 * toh Spring us class ko register karta hai aur container ko
 * automatically initialize karta hai.
 *
 * Isliye hume separately register() aur refresh() methods
 * call karne ki zarurat nahi hoti.
 *
 * @Component Annotation:
 *
 * Is program mein humne @Component("studObj1") ka use karke
 * Bean ka custom name "studObj1" define kiya hai.
 *
 * @Component annotation mein custom Bean name define karne ke baad
 * hum getBean() method mein bhi wahi custom name pass karte hain
 * taaki Spring Container se required Bean retrieve kar sake.
 *
 * Example:
 *
 * @Component("studObj1")
 * public class StudentJavaBeanClass {
 * }
 *
 * Bean retrieve karne ka correct way:
 *
 * context.getBean("studObj1");
 *
 * @Value Annotation:
 *
 * Java Bean class mein humne @Value annotation ka use karke
 * Student ke variables ko values provide ki hain.
 *
 * Is program mein @Value annotation setter methods ke upar use kiya hai.
 * Spring specified values ko setter methods ke parameters mein pass karta hai,
 * aur setter methods un values ko respective instance variables mein
 * assign kar deti hain.
 *
 * Note:
 *
 * Annotation-based configuration ka use karte time hum
 * ClassPathXmlApplicationContext ki jagah
 * AnnotationConfigApplicationContext ka use karte hain.
 *
 */

// Here, we are passing the Java Bean class directly
// to the AnnotationConfigApplicationContext constructor
// instead of passing the package name.
//
// Spring automatically registers the given class and initializes
// the container. Therefore, we do not need to call register()
// and refresh() separately.
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class P2_PrgrmToDemsteJavaAnnotaionUsingComponentAnnotaionForBeanCreationWithPassingPackageNameInConstructorMainApp {

	public static void main(String[] args) {
		
		AnnotationConfigApplicationContext context=new AnnotationConfigApplicationContext(P2_StudentJavaBeanClassUsingComponentAnnotationWithPassingBeanNameInComponentAnnotation.class);

		P2_StudentJavaBeanClassUsingComponentAnnotationWithPassingBeanNameInComponentAnnotation	std1=(P2_StudentJavaBeanClassUsingComponentAnnotationWithPassingBeanNameInComponentAnnotation)context.getBean("studObj1");
		std1.display();
		
	}

}
