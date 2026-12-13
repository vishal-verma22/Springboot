
package Lec9_Autowiring_Usg_XmlBasedConfigurtn_JavaClassFile_JavaAnnotation;

/*
 * PS:
 * Program to demonstrate manual Dependency Injection using XML-based configuration in Spring
 * using ref attribute of <bean> tag in XML.
 * 
==================================================================================================

 * WHY IT IS CALLED MANUAL DEPENDENCY INJECTION?
 *
 * 1. Isse Manual Dependency Injection isliye kaha jata hai kyunki hum khud
 *    XML configuration file mein specify karte hain ki kis Bean ki
 *    dependency kis Bean mein inject karni hai.
 *
 * 2. Yahan Student Bean ko Address Bean ki dependency required hai.
 *
 * 3. Hum XML mein explicitly ref attribute ka use karke Address Bean ka
 *    reference Student Bean ki address property ko provide karte hain.
 *
 * 4. Isliye dependency ko identify aur inject karne ka decision hum
 *    manually XML configuration mein define karte hain.
 *
 * 5. Actual object creation aur dependency injection Spring Container
 *    hi perform karta hai.
 *    
 ** NOTE:
 * 1. Yahan Dependency Injection manually XML configuration ke through perform kiya gaya hai.
 * 2. Yahan Autowiring ka use nahi kiya gaya hai.
 * 
==================================================================================================
 =>WORKING
 * 1. Yahan ClassPathXmlApplicationContext ka use karke XML configuration file load ki hai.
 * 
 * 2. Spring Container XML file mein defined Student aur Address Beans ko create karta hai.
 * 
 * 3. Student class ke andar Address class ka object dependency ke roop mein required hai.
 * 
 * 4. Is dependency ko manually inject karne ke liye XML file mein ref attribute
 *    ka use karke Address Bean ka reference Student Bean ko provide kiya hai.
 * 5. Yahan injection manually isliye kaha gaya hai kyunki hum khud XML configuration
 *    mein specify kar rahe hain ki Student Bean ke address property mein kaunsa
 *    Address Bean inject karna hai.
 * 
 * 6. Spring Container hamare diye gaye ref attribute ke according Address Bean ko
 *    Student Bean ke setter method ke through inject karta hai.
 * 
 * 7. getBean() method ka use karke Student aur Address Bean ke objects retrieve kiye hain.
 * 
 * 8. display() method call karke dono Beans ka data display kiya hai.
 *
 ==================================================================================================
 */

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class P1_springPrgmWithmanuallyxmlBasedDIMainApp {

	public static void main(String args[]) {

		ApplicationContext container = new ClassPathXmlApplicationContext(
				"Lec9_Autowiring_Usg_XmlBasedConfigurtn_JavaClassFile_JavaAnnotation/P1_XmlBasedManualDIConfigurationFile.xml");

		P1_StudentBeanClassForXmlBasedManualDI studObj1 = container.getBean("studObj",
				P1_StudentBeanClassForXmlBasedManualDI.class);

		studObj1.display();

		System.out.println("======================================");

		P1_AddressBeanClassForXmlBasedManualDI addressObj1 = container.getBean("addressObj",
				P1_AddressBeanClassForXmlBasedManualDI.class);

		addressObj1.display();
	}
}
