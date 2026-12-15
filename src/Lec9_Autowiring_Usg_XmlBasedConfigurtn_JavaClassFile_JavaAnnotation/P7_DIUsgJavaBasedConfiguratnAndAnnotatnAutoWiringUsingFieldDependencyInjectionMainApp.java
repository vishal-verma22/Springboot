
package Lec9_Autowiring_Usg_XmlBasedConfigurtn_JavaClassFile_JavaAnnotation;
/*
 * PS:
 *
 * Program to demonstrate Dependency Injection using @Autowired annotation
 * with Field-based Dependency Injection using Java-based configuration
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
 *    Example: Address field → Address type ka Bean.
 *
 * ================================================================================================
 *
 * NOTE:
 *
 * 1. Here, we have used Field-based Dependency Injection using
 *    @Autowired annotation with Java-based configuration & Annotation.
 *
 * 2. Yahan Student class ki address property (field) ke upar
 *    @Autowired annotation lagaya hai.
 *
 * 3. Jaise hi hum dependency wali field ke upar @Autowired lagate hain,
 *    Spring automatically us field ka data type check karta hai aur
 *    matching Bean ko identify karke usmein inject kar deta hai.
 *
 * 4. Yahan address field ka data type Address class hai, isliye Spring
 *    Container matching Address Bean ko identify karke directly
 *    address field mein inject karta hai.
 *
 * 5. Field-based Dependency Injection mein setter method ki need nahi hoti,
 *    kyunki Spring Reflection ka use karke directly private field mein
 *    dependency inject karta hai.
 *
 * 6. Spring internally setAddress() setter method ko call nahi karta.
 *
 * 7. Isliye agar hum Student class mein setAddress() setter method
 *    define nahi bhi karte, tab bhi Field-based Dependency Injection
 *    properly work karega.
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
 * 6. Student class ki address field ke upar @Autowired annotation
 *    lagaya gaya hai.
 *
 * 7. Spring Container address field ka data type check karke matching
 *    Address Bean identify karta hai aur Reflection ke through directly
 *    address field mein inject kar deta hai.
 *
 * 8. Yahan dependency inject karne ke liye manually setter method
 *    call karne ki need nahi hai.
 *
 * 9. getBean() method ka use karke Student aur Address Beans retrieve kiye hain.
 *
 * 10. display() method call karke dono Beans ka data display kiya hai.
 *
 */


import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class P7_DIUsgJavaBasedConfiguratnAndAnnotatnAutoWiringUsingFieldDependencyInjectionMainApp {

	public static void main(String args[]) {

		ApplicationContext container = new AnnotationConfigApplicationContext(
				P7_JavaConfiguratnFileForAutoWiringUsgJavaBasedConfiguratnAndAnnotatnUsingFieldDependencyInjection.class);

		P7_StudentBeanClassForAutoWiringUsgJavaBasedConfiguratnAndAnnotatnUsingFieldDependencyInjection studObj1 = container
				.getBean("studObj1",
						P7_StudentBeanClassForAutoWiringUsgJavaBasedConfiguratnAndAnnotatnUsingFieldDependencyInjection.class);

		studObj1.display();

		System.out.println("======================================");

		P7_AddressBeanClassForAutoWiringUsgJavaBasedConfiguratnAndAnnotatnUsingFieldDependencyInjection addressObj1 = container
				.getBean("addressObj1",
						P7_AddressBeanClassForAutoWiringUsgJavaBasedConfiguratnAndAnnotatnUsingFieldDependencyInjection.class);

		addressObj1.display();
	}
}
