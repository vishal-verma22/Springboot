package Lec9_Autowiring_Usg_XmlBasedConfigurtn_JavaClassFile_JavaAnnotation;


/*
 * Note:
 * In this program, we have used the following Bean Classes:
 *
 * 1. P2_StudentBeanClassForDIUsgXmlBasedAutoWiringWithByNameMode.java
 * 2. P2_SubjectBeanClassForDIUsgXmlBasedAutoWiringWithByNameMode.java
 * 3. P2_AddressBeanClassForDIUsgXmlBasedAutoWiringWithByNameMode.java
 *
 * PS:
 * Program to demonstrate Dependency Injection using XML-based Autowiring
 * with byType mode in Spring.
 *
 * ========================================================================
 *
 * AUTOWIRING:
 *
 * Autowiring is a feature of Spring Framework in which Spring Container
 * automatically identifies and injects the required dependency into a
 * dependent Bean without explicitly specifying the dependency reference.
 *
 * TYPES / APPROACHES OF DEPENDENCY CONFIGURATION:
 *
 * 1. XML-Based Autowiring
 * 2. Annotation-Based Dependency Injection
 * 3. Java-Based Configuration
 * 4. Component Scanning
 *
 * 1. XML-Based Autowiring:
 *    Dependency injection is performed by configuring autowiring
 *    in the XML configuration file.
 *
 *    MODES OF AUTOWIRING IN XML:
 *
 *    i. no
 *    ii. byName
 *    iii. byType
 *    iv. constructor
 *
 *    i. no:
 *       No autowiring is performed. It is the default mode.
 *
 *    ii. byName:
 *        Spring matches the dependency property's name with the
 *        Bean ID or registered Bean name defined in the XML file.
 *
 *        - It uses setter method DI internally.
 *
 *    iii. byType:
 *         Spring matches the dependency property's data type with
 *         the available Bean's class type.
 *
 *         - It uses setter method DI internally.
 *         - byType → Bean ka type match karta hai. Multiple matching Beans hone par ambiguity ho sakti hai..
          
         NOTE: AMBIGUITY IN byType AUTOWIRING:
 *
 * 			CASE 1: ONE PROPERTY AND TWO MATCHING BEANS
 *
 * 			1. Maan lo Student Bean class mein Address type ki sirf ek property hai:
 			   private Address address;
 *			2. Aur XML configuration file mein Address type ke 2 Beans define kiye hain:
 *				<bean id="address1" class="Address"/>
 *       		<bean id="address2" class="Address"/>
 *
 * 			3. Ab agar hum autowire="byType" use karte hain, toh Spring
 *    		   address property ka data type check karega.
 *
 * 			4. Dono XML Beans ka type Address hai. Isliye Spring confuse ho jayega
 *    		   ki address property mein address1 inject kare ya address2.
 *
 * 			5. Is situation mein Ambiguity Error aa sakta hai.
 *
 *
 * 			CASE 2: TWO PROPERTIES AND TWO MATCHING BEANS
 *
 * 			1. Maan lo Student Bean class mein Address type ki 2 properties hain:
 *
 *       			private Address address1;
 *       			private Address address2;
 *
 * 			2. Aur XML configuration file mein Address type ke 2 Beans define kiye hain:
 *
 *       		<bean id="address1" class="Address"/>
 *       		<bean id="address2" class="Address"/>
 *
 * 			3. Ab agar hum autowire="byType" use karte hain, toh Spring
 *    		   dono properties ka data type check karega.
 *
 * 			4. Dono properties ka type Address hai aur dono XML Beans ka
 *             type bhi Address hai.
 *
 * 			5. Spring property ke naam ko Bean ID ke saath match nahi karta.
 *    		   Isliye woh decide nahi kar sakta ki kaunsa Bean kis property
 *    		   mein inject karna hai.
 *
 * 			6. Is situation mein bhi Ambiguity Error aa sakta hai.
 *
 *
 * 			CONCLUSION:
 *
 * 				byType mein Spring dependency ka type match karta hai, Bean ka naam nahi.
 * 				Isliye har dependency type ke liye ek hi matching Bean available
 * 				hona chahiye.
 *
 * 				Agar multiple matching Beans available hain, toh Spring ko
 * 				@Qualifier ya primary configuration jaise additional instructions
 * 				dene pad sakte hain.
 

 *
 *    iv. constructor:
 *        Spring injects dependencies by matching constructor parameter
 *        types with the available Beans.
 *
 * 2. Annotation-Based Dependency Injection:
 *    Dependency injection is performed using annotations like @Autowired.
 *
 *    a. Using @Autowired with setter method.
 *    b. Using @Autowired with constructor.
 *    c. Using @Autowired with instance variable (Field Injection).
 *
 * 3. Java-Based Configuration:
 *    Beans and their dependencies are configured using Java configuration
 *    classes with @Configuration and @Bean.
 *
 * 4. Component Scanning:
 *    Spring automatically detects classes annotated with @Component
 *    and its specializations using @ComponentScan and registers them as Beans.
 *
 * NOTE:
 * 1. XML-Based Autowiring uses autowire modes.
 * 2. Annotation-Based DI uses annotations like @Autowired.
 * 3. Java-Based Configuration uses @Configuration and @Bean.
 * 4. Component Scanning is used to detect and register component Beans.
 *
 * ========================================================================
 *
 * Main Logic:
 *
 * 1. Yahan ClassPathXmlApplicationContext ka use karke XML configuration
 *    file load ki hai.
 *
 * 2. Spring Container XML file mein defined Student, Address aur Subject
 *    Beans ko create karta hai.
 *
 * 3. Student Bean mein Address aur Subject Beans ki dependencies required hain.
 *
 * 4. Yahan XML mein autowire="byType" ka use kiya hai, jisme Spring
 *    dependent class ki dependency property ke data type ke according
 *    matching Bean search karta hai.
 *
 * 5. Student class mein address aur subject naam ki non-primitive
 *    dependency properties hain.
 *
 * 6. Spring Container address property ke type ke according Address Bean
 *    aur subject property ke type ke according Subject Bean identify karta hai.
 *
 * 7. Matching Beans ko setter methods ke through automatically inject karta hai.
 *
 * 8. Yahan manually ref attribute provide nahi kiya hai.
 *    Spring Container automatically matching Beans ko identify karke
 *    dependencies inject karta hai.
 *
 * 9. getBean() method ka use karke Student, Address aur Subject Beans
 *    ke objects retrieve kiye hain.
 *
 * 10. display() method call karke sabhi Beans ka data display kiya hai.
 *
 * NOTE: SETTER METHOD AND CONSTRUCTOR REQUIREMENT:
 *
 * 1. XML-Based Autowiring:
 *
 *    a. byName & byType::
 *       - Dependency property ke corresponding setter method ko
 *         Java Bean class mein define karna zaroori hai.
 *       - XML configuration file mein dependency ke liye manually
 *         <property> tag aur ref attribute define karne ki requirement
 *         nahi hoti, kyunki Spring automatically matching Bean identify
 *         karke dependency inject karta hai.
 *
 *       
 *    b. constructor:
 *       - Java Bean class mein required parameterized constructor
 *         define karna zaroori hai.
 *       - Setter method define karne ki requirement nahi hoti,
 *         kyunki Spring constructor ke through dependency inject karta hai.
 *         
 *         
 * 1. Yahan XML-Based Autowiring ka use kiya gaya hai.
 * 2. byType mode mein dependency property ka data type aur matching
 *    Bean ka class type compatible hona chahiye.
 * 3. Agar same type ke multiple matching Beans available hain,
 *    toh byType autowiring ambiguity error de sakta hai.
 *
 * ========================================================================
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
