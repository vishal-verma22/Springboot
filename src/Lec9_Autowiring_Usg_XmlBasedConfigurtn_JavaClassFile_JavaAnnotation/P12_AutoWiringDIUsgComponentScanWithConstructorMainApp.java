
package Lec9_Autowiring_Usg_XmlBasedConfigurtn_JavaClassFile_JavaAnnotation;

/*
*
* NOTE:
*
* PS:
*
* Program to demonstrate Constructor-based Dependency Injection
* using @Autowired annotation with Component Scanning in Spring.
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
* 4. Student class ke constructor mein Address class ka object
*    parameter ke roop mein pass kiya hai.
*
* 5. Spring constructor parameter ka data type check karta hai aur
*    matching Address Bean find karke constructor ke through
*    dependency inject karta hai.
*
* 6. Constructor-based Dependency Injection mein dependency inject
*    karne ke liye setter method required nahi hai.
*
* 7. Student class ke constructor parameters par @Value annotation
*    ka use karke name aur rollNo ki values configure ki hain.
*
* 8. Spring 4.3 onwards, agar class mein only one constructor available
*    hai, toh @Autowired annotation optional hai.
*
* 9. Agar class mein multiple constructors available hain, toh
*    dependency injection ke liye selected constructor par
*    @Autowired annotation specify kar sakte hain.
*
* 10. Main method mein AnnotationConfigApplicationContext ka use karke
*     Java-based Configuration class load ki hai.
*
* 11. Uske baad getBean() method ka use karke Student aur Address
*     Beans retrieve kiye hain aur unke display() methods call kiye hain.
*
* ================================================================================================
*
*/
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class P12_AutoWiringDIUsgComponentScanWithConstructorMainApp {

	public static void main(String args[]) {

		ApplicationContext container = new AnnotationConfigApplicationContext(
				P12_JavaConfiguratnFileForAutoWiringUsgComponentScanWithConstructor.class);

		P12_StudentBeanClassForAutoWiringUsgComponentScanWithConstructor studObj1 = container.getBean("studentObj",
				P12_StudentBeanClassForAutoWiringUsgComponentScanWithConstructor.class);

		
		studObj1.display();

		System.out.println("======================================");

		P12_AddressBeanClassForAutoWiringUsgComponentScanWithConstructor addressObj1 = container.getBean("addressObj",
				P12_AddressBeanClassForAutoWiringUsgComponentScanWithConstructor.class);

		addressObj1.display();
	}
}
