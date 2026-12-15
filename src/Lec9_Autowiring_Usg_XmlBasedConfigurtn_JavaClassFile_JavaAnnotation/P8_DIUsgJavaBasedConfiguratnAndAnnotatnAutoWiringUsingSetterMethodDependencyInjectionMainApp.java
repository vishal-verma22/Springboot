
package Lec9_Autowiring_Usg_XmlBasedConfigurtn_JavaClassFile_JavaAnnotation;
/*
 * PS:
 *
 * Program to demonstrate Dependency Injection using @Autowired annotation
 * with Setter Method-based Dependency Injection using Java-based configuration
 * and Annotation in Spring.
 *
 * ================================================================================================
 *
 * WHY @Autowired ANNOTATION IS USED?
 *
 * 1. @Autowired annotation ka use dependency ko automatically inject karne
 *    ke liye kiya jata hai.
 *
 * 2. Jab hum @Autowired annotation ka use field, setter method ya constructor par karte hain,
 *    toh Spring us field ya method/constructor ke parameter ka data type check karta hai
 *    aur usi data type ka matching Bean (object) find karke inject kar deta hai.
 *
 * 3. @Autowired annotation dependency ko class type ke basis par match karta hai.
 *    Ye XML-based Autowiring ke byType mode ke similar hai.
 *
 *    Example: Address parameter → Address type ka Bean.
 *
 * ================================================================================================
 *
 * NOTE:
 *
 * 1. Here, we have used Setter Method-based Dependency Injection using
 *    @Autowired annotation with Java-based configuration & Annotation.
 *
 * 2. Yahan Student class ke setAddress() setter method ke upar
 *    @Autowired annotation lagaya hai.
 *
 * 3. Jaise hi hum setter method ke upar @Autowired annotation lagate hain,
 *    Spring setter method ke parameter ka data type check karta hai aur
 *    matching Bean ko identify karke setter method ke through inject karta hai.
 *
 * 4. Yahan setAddress() method ka parameter Address type ka hai,
 *    isliye Spring matching Address Bean ko identify karke setAddress()
 *    method ke through inject karta hai.
 *
 * 5. Setter Method-based Dependency Injection mein setter method required hai,
 *    kyunki Spring dependency inject karne ke liye internally setter method
 *    ko call karta hai.
 *
 * 6. Isliye agar hum setAddress() setter method define nahi karte,
 *    toh Setter Method-based Dependency Injection perform nahi ho payega.
 *
 * ================================================================================================
 *
 * WORKING:
 *
 * 1. Yahan AnnotationConfigApplicationContext ka use karke Java-based
 *    configuration class load ki hai.
 *
 * 2. @Configuration annotation batata hai ki ye class Spring
 *    configuration class hai.
 *
 * 3. @Bean annotation ka use karke Student aur Address Beans define kiye hain.
 *
 * 4. Spring Container @Bean methods ke through Student aur Address
 *    Beans create aur manage karta hai.
 *
 * 5. Student class ke andar Address class ka object dependency ke roop
 *    mein required hai.
 *
 * 6. Student class ke setAddress() setter method ke upar
 *    @Autowired annotation lagaya gaya hai.
 *
 * 7. Spring Container setter method ke parameter ka data type check karke
 *    matching Address Bean identify karta hai.
 *
 * 8. Spring internally setAddress() setter method ko call karke
 *    Address Bean ko Student Bean mein inject karta hai.
 *
 * 9. getBean() method ka use karke Student aur Address Beans retrieve kiye hain.
 *
 * 10. display() method call karke dono Beans ka data display kiya hai.
 *
 */


import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class P8_DIUsgJavaBasedConfiguratnAndAnnotatnAutoWiringUsingSetterMethodDependencyInjectionMainApp {

	public static void main(String args[]) {

		ApplicationContext container = new AnnotationConfigApplicationContext(
				P8_JavaConfiguratnFileForAutoWiringUsgJavaBasedConfiguratnAndAnnotatnUsingSetterMethdDependencyInjection.class);

		P8_StudentBeanClassForAutoWiringUsgJavaBasedConfiguratnAndAnnotatnUsgSetterMethdDependencyInjection studObj1 = container
				.getBean("studObj1",
						P8_StudentBeanClassForAutoWiringUsgJavaBasedConfiguratnAndAnnotatnUsgSetterMethdDependencyInjection.class);

		studObj1.display();

		System.out.println("======================================");

		P8_AddressBeanClassForAutoWiringUsgJavaBasedConfiguratnAndAnnotatnUsingSetterDependencyInjection addressObj1 = container
				.getBean("addressObj1",
						P8_AddressBeanClassForAutoWiringUsgJavaBasedConfiguratnAndAnnotatnUsingSetterDependencyInjection.class);

		addressObj1.display();
	}
}
