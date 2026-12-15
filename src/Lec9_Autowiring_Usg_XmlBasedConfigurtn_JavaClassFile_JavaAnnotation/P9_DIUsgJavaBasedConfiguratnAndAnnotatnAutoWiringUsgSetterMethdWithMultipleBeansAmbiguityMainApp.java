
package Lec9_Autowiring_Usg_XmlBasedConfigurtn_JavaClassFile_JavaAnnotation;

 /*
 * PS:
 *
 * Program to demonstrate ambiguity in Setter Method-based Dependency
 * Injection using @Autowired annotation when multiple Beans of the
 * same type are available in Spring and resolving the ambiguity
 * using @Qualifier annotation.
 *
 *
 
 * NOTE:
 *
 * 1. Ambiguity can occur in all three types of Dependency Injection:
 *    Field-based, Setter Method-based and Constructor-based Dependency Injection.
 *    which is similar to xml ByType
 *    
 * 2. Jab same data type ke multiple Beans Spring Container mein available hote hain,
 *    toh Spring decide nahi kar pata ki kaunsa Bean inject karna hai.
 *
 * 3. Is situation mein Spring NoUniqueBeanDefinitionException throw karta hai.
 *
  * 4. Ambiguity ko resolve karne ke liye hum @Qualifier ya @Primary annotation
 *    ka use kar sakte hain.
 *
 *    @Qualifier annotation ko us field, setter method ya constructor parameter
 *    ke upar use karte hain jahan dependency inject karni hoti hai.
 *
 *    @Qualifier ke andar jis Bean ko inject karna hai, uska naam specify karte hain.
 *    Example: @Qualifier("addressObj2")
 *    
 * 5. @Qualifier annotation ka use karke hum specific Bean ka name specify
 *    kar sakte hain, jise Spring dependency ke roop mein inject karega.
 *
 * 6. @Primary annotation ka use karke hum kisi ek Bean ko preference de sakte hain.
 *
 * NOTE: Ye concept Field, Setter Method aur Constructor-based
 * Dependency Injection teeno ke liye same hai.
 *
 * ================================================================================================
 *

 * 
 */


import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class P9_DIUsgJavaBasedConfiguratnAndAnnotatnAutoWiringUsgSetterMethdWithMultipleBeansAmbiguityMainApp {

	public static void main(String args[]) {

		ApplicationContext container = new AnnotationConfigApplicationContext(
				P9_JavaConfiguratnFileForAutoWiringUsgJavaBasedConfiguratnAndAnnotatnUsgSetterMethdWithMultipleBeansAmbiguity.class);

		P9_StudentBeanClassForAutoWiringUsgJavaBasedConfiguratnAndAnnotatnUsingSetterMethodWithMultipleBeansAmbiguity studObj1 = container
				.getBean("studObj1",
						P9_StudentBeanClassForAutoWiringUsgJavaBasedConfiguratnAndAnnotatnUsingSetterMethodWithMultipleBeansAmbiguity.class);

		studObj1.display();

		System.out.println("======================================");

		P8_AddressBeanClassForAutoWiringUsgJavaBasedConfiguratnAndAnnotatnUsingSetterDependencyInjection addressObj1 = container
				.getBean("addressObj1",
						P8_AddressBeanClassForAutoWiringUsgJavaBasedConfiguratnAndAnnotatnUsingSetterDependencyInjection.class);

		addressObj1.display();
	}
}
