
package Lec9_Autowiring_Usg_XmlBasedConfigurtn_JavaClassFile_JavaAnnotation;

/*
 *
 * NOTE:
 *
 * In this program, we have reused the following Bean classes:
 * 1. P8_StudentBeanClassForAutoWiringUsgJavaBasedConfiguratnAndAnnotatnUsgSetterMethdDependencyInjection
 * 2. P8_AddressBeanClassForAutoWiringUsgJavaBasedConfiguratnAndAnnotatnUsingSetterDependencyInjection
 *
 * PS:
 *
 * Program to demonstrate Setter Method-based Dependency Injection
 * using @Autowired annotation with XML-based Bean configuration
 * and Annotation-based Autowiring in Spring.
 *
 *=>Isme ham xml File aur java based Configuration file + annotaion ka use kr rhe he
 * ================================================================================================
 *
 * NOTE:
 *
 * 1. Yahan humne XML-based configuration ka use karke Student aur
 *    Address ke Beans create kiye hain.
 *
 * 2. XML file mein <context:annotation-config> tag ka use kiya hai,
 *    jo Spring mein annotation-based configuration ko enable karta hai.
 *
 * 3. Student class ke setAddress() setter method par @Autowired
 *    annotation use kiya gaya hai.
 *
 * 4. Jab Spring Student Bean create karta hai, toh @Autowired annotation
 *    ke through Address type ka matching Bean find karta hai aur
 *    internally setAddress() setter method call karke dependency inject karta hai.
 *
 * 5. Is program mein Bean creation XML file se ho raha hai,
 *    jabki Dependency Injection @Autowired annotation ke through ho raha hai.
 *
 * 6. Yahan humne manually <property> tag mein Address Bean ka ref
 *    specify nahi kiya hai. Spring @Autowired ke through matching
 *    Address Bean automatically inject karta hai.
 *
 * 7. Main method mein ClassPathXmlApplicationContext ka use karke
 *    XML configuration file load ki hai.
 *
 * 8. Uske baad getBean() method ka use karke Student aur Address
 *    Beans retrieve kiye hain aur display() method call kiya hai.
 *
 * ================================================================================================
 *
 */



import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class P10_DIUsgJavaBasedConfiguratnAndAnnotatnAutoWiringWithXmlFileMainApp {

	public static void main(String args[]) {

		ApplicationContext container = new ClassPathXmlApplicationContext("Lec9_Autowiring_Usg_XmlBasedConfigurtn_JavaClassFile_JavaAnnotation/P10_XmlBasedConfiguratnFileForAutoWiringUsgJavaBasedConfiguratnAndAnnotatn.xml");
		P8_StudentBeanClassForAutoWiringUsgJavaBasedConfiguratnAndAnnotatnUsgSetterMethdDependencyInjection studObj1 = container
				.getBean("studObj1",
						P8_StudentBeanClassForAutoWiringUsgJavaBasedConfiguratnAndAnnotatnUsgSetterMethdDependencyInjection.class);

		studObj1.display();

		System.out.println("======================================");

		P8_AddressBeanClassForAutoWiringUsgJavaBasedConfiguratnAndAnnotatnUsingSetterDependencyInjection addressObj1 = container
				.getBean("addObj1",
						P8_AddressBeanClassForAutoWiringUsgJavaBasedConfiguratnAndAnnotatnUsingSetterDependencyInjection.class);

		addressObj1.display();
	}
}
