
package Lec9_Autowiring_Usg_XmlBasedConfigurtn_JavaClassFile_JavaAnnotation;
/*NOTE:
 * For bean class we used P1 ie  ->P1_AddressBeanClassForXmlBasedManualDI
 * 						 	    ->P1_StudentBeanClassForXmlBasedManualDI
 * PS:
 *
 * Program to demonstrate manual Dependency Injection using Java-based
 * configuration in Spring using setter method.
 
==================================================================================================

 * WHY IT IS CALLED MANUAL DEPENDENCY INJECTION?
 *
 * 1. Isse Manual Dependency Injection isliye kaha jata hai kyunki hum khud
 *    Java configuration class mein specify karte hain ki kis Bean ki
 *    dependency kis Bean mein inject karni hai.
 *
 * 2. Yahan Student Bean ko Address Bean ki dependency required hai.
 *
 * 3. Hum manually creatingAddressObj1() method call karke Address Bean ka
 *    object create karte hain aur Student Bean ke address property mein
 *    setter method ke through inject karte hain.
 *
 * 4. Isliye dependency ko identify aur inject karne ka decision hum
 *    manually Java configuration class mein define karte hain.
 *
 * 5. Actual Bean creation, management aur dependency injection Spring
 *    Container hi perform karta hai.
 *
 * NOTE:
 *
 * 1. Yahan Dependency Injection manually Java-based configuration ke
 *    through perform kiya gaya hai.
 *
 * 2. Yahan Autowiring ka use nahi kiya gaya hai.
 
==================================================================================================

 * WORKING:
 *
 * 1. Yahan AnnotationConfigApplicationContext ka use karke Java
 *    configuration class load ki hai.
 *
 * 2. @Configuration annotation batata hai ki ye class Spring
 *    configuration class hai.
 *
 * 3. @Bean annotation ka use karke Student aur Address Beans define kiye hain.
 *
 * 4. Spring Container @Bean methods ko call karke Student aur Address
 *    Beans create aur manage karta hai.
 *
 * 5. Student class ke andar Address class ka object dependency ke roop
 *    mein required hai.
 *
 * 6. creatingStudObj1() method ke andar creatingAddressObj1() method
 *    call karke Address Bean ko manually Student Bean mein inject kiya hai.
 *
 * 7. Yahan stud1.setAddress() setter method ke through dependency inject
 *    ki gayi hai.
 *
 * 8. Isliye ise Setter-based Manual Dependency Injection using
 *    Java-based configuration kaha jata hai.
 *
 * 9. getBean() method ka use karke Student aur Address Beans retrieve kiye hain.
 *
 * 10. display() method call karke dono Beans ka data display kiya hai.
 */

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class P6_SpringPrgmWithManuallyInjectingJavaBasedDIMainApp {

	public static void main(String args[]) {

		ApplicationContext container = new AnnotationConfigApplicationContext(
				P6_JavaConfiguratnFileForManuallyInjectingJavaBasedDI.class);

		P1_StudentBeanClassForXmlBasedManualDI studObj1 = container.getBean("studObj1",
				P1_StudentBeanClassForXmlBasedManualDI.class);

		studObj1.display();

		System.out.println("======================================");

		P1_AddressBeanClassForXmlBasedManualDI addressObj1 = container.getBean("addressObj1",
				P1_AddressBeanClassForXmlBasedManualDI.class);

		addressObj1.display();
	}
}
