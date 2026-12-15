
package Lec9_Autowiring_Usg_XmlBasedConfigurtn_JavaClassFile_JavaAnnotation;


/*
 *
 * NOTE:
 *
 * PS:
 *
 * Program to demonstrate Field-based Dependency Injection
 * using @Autowired annotation with Component Scanning  in Spring.
 *
 * ================================================================================================
 *
 * NOTE:
 *
 * 1. Yahan humne Java-based configuration ka use kiya hai
 *    using @Configuration annotation.
 *
 * 2. @ComponentScan annotation ka use karke Spring ko bataya hai
 *    ki given package mein @Component annotated classes ko scan kare.
 *
 * 3. Student aur Address classes par @Component annotation use kiya hai,
 *    jisse Spring automatically unke Beans create aur register karta hai.
 *
 * 4. Student class ki address property par @Autowired annotation
 *    use kiya hai, jisse Spring matching Address Bean find karke
 *    directly field mein dependency inject karta hai.
 *
 * 5. Is program mein Field-based Dependency Injection use kiya hai.
 *    Isliye dependency inject karne ke liye setter method required nahi hai.
 *
 * 6. Student class mein @Value annotation ka use karke name aur
 *    rollNo properties ki values configure ki hain.
 *
 * 7. Main method mein AnnotationConfigApplicationContext ka use karke
 *    Java-based Configuration class load ki hai.
 *
 * 8. Uske baad getBean() method ka use karke Student aur Address
 *    Beans retrieve kiye hain aur unke display() methods call kiye hain.
 *
 * ================================================================================================
 *
 */




import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class P11_AutoWiringDIUsgComponentScanWithConstructorMainApp {

	public static void main(String args[]) {

		ApplicationContext container = new AnnotationConfigApplicationContext(P11_JavaConfiguratnFileForAutoWiringUsgComponentScanWithConstructor.class);
	
		
		P11_StudentBeanClassForAutoWiringUsgComponentScanWithConstructor studObj1 = container
				.getBean("studObj",
						P11_StudentBeanClassForAutoWiringUsgComponentScanWithConstructor.class);

		studObj1.display();

		System.out.println("======================================");

		P11_AddressBeanClassForAutoWiringUsgComponentScanWithField addressObj1 = container
				.getBean("addObj",
						P11_AddressBeanClassForAutoWiringUsgComponentScanWithField.class);

		addressObj1.display();
	}
}
