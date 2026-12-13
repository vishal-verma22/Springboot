package Lec9_Autowiring_Usg_XmlBasedConfigurtn_JavaClassFile_JavaAnnotation;


/*
 * PS:
 * Program to demonstrate Dependency Injection using XML-based Autowiring
 * with byName mode in Spring.
 * 
 ==================================================================
  Autowiring is a feature of Spring Framework in which Spring Container
  automatically identifies and injects the required dependency into a
  dependent Bean without explicitly specifying the dependency reference.
 *
 * TYPES / APPROACHES OF AUTOWIRING:
 * 1. XML-Based Autowiring
 * 2. Annotation-Based Autowiring
 * 3. Java-Based Configuration Autowiring
 * 4. Component Scanning based Autowiring

 * 1. XML-Based Autowiring:
 *    Dependency injection is performed by configuring autowiring
 *    in the XML configuration file.
 *
  MODES OF AUTOWIRING in xml : 
 * i. no
 * ii. byName
 *iii. byType
 * iv. constructor
  
  .i no:
 *    No Autowiring is performed. It is the default mode.
 *
 * ii. byName:
 *    Spring matches the dependency property's name with the Bean ID or
 *    registered Bean name defined in the XML configuration file.
 *   -Its uses setter method Di internally
 *
 * iii. byType:
 *    Spring matches the dependency property's data type with the
 *    available Bean's class type.
 *
 * iv. constructor:
 *    Spring injects dependencies by matching constructor parameter types
 *    with the available Beans.
 *

 *
 * 2. Annotation-Based Autowiring:
 *    Dependency injection is performed using @Autowired annotation.
 *
 *    a. Using @Autowired with setter method
 *    b. Using @Autowired with constructor
 *    c. Using @Autowired with instance variable (Field Injection)
 *
 * 3. Java-Based Configuration:
 *    Dependency injection is configured using Java configuration
 *    classes with @Configuration and @Bean.
 *
 * 4. Component Scanning:
 *    Spring automatically detects classes annotated with
 *    @Component and its specializations using @ComponentScan
 *    and registers them as Beans.
 *
 * NOTE:
 * 1. XML-Based Autowiring uses autowire modes.
 * 2. Annotation-Based Autowiring uses annotations like @Autowired.
 * 3. Java-Based Configuration uses @Configuration and @Bean.
 * ========================================================================
 * Main Logic:
 *
 * 1. Yahan ClassPathXmlApplicationContext ka use karke XML configuration file load ki hai.
 *
 * 2. Spring Container XML file mein defined Student aur Address Beans ko create karta hai.
 *
 * 3. Student Bean mein Address Bean ki dependency required hai.
 *
 * 4. Yahan XML mein autowire="byName" ka use kiya hai, jisme Spring
 *    dependent class ki dependency property ke name ke according XML
 *    configuration file mein matching Bean ID search karta hai.
 *
 * 5. Student class mein address naam ki dependency property hai,
 *    isliye Spring Container XML file mein address naam ki Bean ID
 *    search karta hai aur matching Bean ko automatically inject karta hai.
 *
 * 6. Yahan manually ref attribute provide nahi kiya hai. Spring Container
 *    automatically matching Bean ko identify karke dependency inject karta hai.
 *
 * 7. getBean() method ka use karke Student aur Address Bean ke objects retrieve kiye hain.
 *
 * 8. display() method call karke dono Beans ka data display kiya hai.
 *
 
 * NOTE:
 *
 * 1. Yahan XML-based Autowiring ka use kiya gaya hai.
 * 2. byName mode mein property name aur Bean ID same hona chahiye.
 *
 */


import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class P3_DIUsgXmlBasedAutoWiringWithByTypeModeMainApp {	
	

	public static void main(String args[]) {

		ApplicationContext container = new ClassPathXmlApplicationContext(
				"Lec9_Autowiring_Usg_XmlBasedConfigurtn_JavaClassFile_JavaAnnotation/P3_DIUsgXmlBasedAutoWiringWithByNameModeConfigurationFile.xml");

		 P2_StudentBeanClassForDIUsgXmlBasedAutoWiringWithByNameMode studObj1 = container.getBean("studObj",
				 P2_StudentBeanClassForDIUsgXmlBasedAutoWiringWithByNameMode.class);
		studObj1.display();

		
		System.out.println("======================================");
		P2_AddressBeanClassForDIUsgXmlBasedAutoWiringWithByNameMode addressObj1 = container.getBean("address",
				P2_AddressBeanClassForDIUsgXmlBasedAutoWiringWithByNameMode.class);
		addressObj1.display();
		
		
		

		System.out.println("======================================");
		
		P2_SubjectBeanClassForDIUsgXmlBasedAutoWiringWithByNameMode subjectObj1 = container.getBean("subject",
				P2_SubjectBeanClassForDIUsgXmlBasedAutoWiringWithByNameMode.class);
		subjectObj1.display();

	}

}
