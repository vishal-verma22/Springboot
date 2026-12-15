package Lec9_Autowiring_Usg_XmlBasedConfigurtn_JavaClassFile_JavaAnnotation;


/*
 * NOTE:
 *
 * In this program, we have used the following Bean Classes:
 *
 * 1. P2_StudentBeanClassForDIUsgXmlBasedAutoWiringWithByNameMode.java
 *
 * 2. P2_SubjectBeanClassForDIUsgXmlBasedAutoWiringWithByNameMode.java
 *
 * 3. P2_AddressBeanClassForDIUsgXmlBasedAutoWiringWithByNameMode.java
 *
 * ========================================================================
 *
 * PS:
 *
 * Program to demonstrate Dependency Injection using XML-based Autowiring
 * with byType mode in Spring and to demonstrate ambiguity when multiple
 * Beans of the same type are available (2 Beans and 2 Dependency Property)
 * and resolving it using the autowire-candidate attribute.
 
 *
 * ========================================================================
 *
 * AUTOWIRING:
 *
 * Autowiring is a feature of Spring Framework in which Spring Container
 * automatically identifies and injects the required dependency into a
 * dependent Bean without explicitly specifying the dependency reference.
 *
 * ========================================================================
 *
 * TYPES / APPROACHES OF DEPENDENCY CONFIGURATION:
 *
 * 1. XML-Based Autowiring
 * 2. Annotation-Based Dependency Injection
 * 3. Java-Based Configuration
 * 4. Component Scanning
 *
 * 1. XML-Based Autowiring:
 *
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
 *
 *       No autowiring is performed. It is the default mode.
 *
 *    ii. byName:
 *
 *        Spring matches the dependency property's name with the
 *        Bean ID or registered Bean name defined in the XML file.
 *
 *        - It uses setter method DI internally.
 *
 *    iii. byType:
 *
 *         Spring matches the dependency property's data type with
 *         the available Bean's class type.
 *
 *         - It uses setter method DI internally.
 *
 *         - byType -> Bean ka type match karta hai. Multiple matching
 *           Beans hone par ambiguity ho sakti hai.
 *
 *         NOTE: AMBIGUITY IN byType AUTOWIRING:
 *
 *         Agar same type ke multiple matching Beans available hain,
 *         toh Spring decide nahi kar pata ki kaunsa Bean inject karna hai.
 *         Is situation ko Ambiguity kehte hain.
 *
 *         CASE 1: TWO BEANS AND ONE DEPENDENCY PROPERTY
 *
 *         CASE 2: TWO BEANS AND TWO DEPENDENCY PROPERTIES
 *
 *         SOLUTIONS TO RESOLVE AMBIGUITY:
 *
 *         1. SINGLE MATCHING BEAN:
 *
 *            - Required dependency type ka sirf ek matching Bean
 *              available rakho.
 *
 *            - Isse Spring easily matching Bean identify karke
 *              dependency inject kar sakta hai.
 *
 *         2. USING primary ATTRIBUTE:
 *
 *            - Agar same type ke multiple Beans available hain,
 *              toh kisi ek preferred Bean par primary="true"
 *              attribute use kar sakte hain.
 *
 *            Example:
 *
 *              <bean id="address1" class="Address" primary="true"/>
 *              <bean id="address2" class="Address"/>
 *
 *            - Isse Spring address1 Bean ko preference dega.
 *
 *            - Agar multiple properties same type ki hain, toh
 *              primary Bean un sab mein inject ho sakta hai.
 *
 *         3. USING autowire-candidate ATTRIBUTE:
 *
 *            - Kisi Bean ko automatic autowiring ke liye exclude
 *              karne ke liye autowire-candidate="false" use kar sakte hain.
 *
 *            Example:
 *
 *              <bean id="address1" class="Address"/>
 *              <bean id="address2" class="Address"
 *                    autowire-candidate="false"/>
 *
 *            - Ab address2 Bean automatic autowiring ke liye
 *              candidate nahi rahega.
 *
 *         4. USING MANUAL DEPENDENCY INJECTION:
 *
 *            - XML mein manually ref attribute use karke decide
 *              kar sakte hain ki kis property mein kaunsa Bean inject ho.
 *
 *            Example:
 *
 *              <property name="address1" ref="address1"/>
 *              <property name="address2" ref="address2"/>
 *
 *            - Is approach mein Spring ko manually dependency
 *              reference provide kiya jata hai.
 *
 *         5. USING @Qualifier:
 *
 *            - Annotation-Based Dependency Injection mein
 *              @Qualifier annotation ka use kar sakte hain.
 *
 *            - Isse multiple matching Beans mein se required
 *              Bean ko identify kar sakte hain.
 *
 *         CONCLUSION:
 *
 *         - byType mein Spring dependency ka type match karta hai,
 *           Bean ka name nahi.
 *
 *         - Ek dependency type ke multiple matching Beans hone par
 *           ambiguity create ho sakti hai.
 *
 *         - Ambiguity resolve karne ke liye primary, autowire-candidate,
 *           manual ref ya Annotation-Based DI mein @Qualifier use
 *           kar sakte hain.
 *
 *    iv. constructor:
 *
 *        Spring injects dependencies by matching constructor parameter
 *        types with the available Beans.
 *
 * ========================================================================
 *
 * 2. Annotation-Based Dependency Injection:
 *
 *    Dependency injection is performed using annotations like @Autowired.
 *
 *    a. Using @Autowired with setter method.
 *    b. Using @Autowired with constructor.
 *    c. Using @Autowired with instance variable (Field Injection).
 *
 * ========================================================================
 *
 * 3. Java-Based Configuration:
 *
 *    Beans and their dependencies are configured using Java configuration
 *    classes with @Configuration and @Bean.
 *
 * ========================================================================
 *
 * 4. Component Scanning:
 *
 *    Spring automatically detects classes annotated with @Component
 *    and its specializations using @ComponentScan and registers them as Beans.
 *
 * ========================================================================
 *
 * NOTE:
 *
 * 1. XML-Based Autowiring uses autowire modes.
 *
 * 2. Annotation-Based DI uses annotations like @Autowired.
 *
 * 3. Java-Based Configuration uses @Configuration and @Bean.
 *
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
 * ========================================================================
 *
 * NOTE: SETTER METHOD AND CONSTRUCTOR REQUIREMENT:
 *
 * 1. XML-Based Autowiring:
 *
 *    a. byName & byType:
 *
 *       - Dependency property ke corresponding setter method ko
 *         Java Bean class mein define karna zaroori hai.
 *
 *       - XML configuration file mein dependency ke liye manually
 *         <property> tag aur ref attribute define karne ki requirement
 *         nahi hoti, kyunki Spring automatically matching Bean identify
 *         karke dependency inject karta hai.
 *
 *    b. constructor:
 *
 *       - Java Bean class mein required parameterized constructor
 *         define karna zaroori hai.
 *
 *       - Setter method define karne ki requirement nahi hoti,
 *         kyunki Spring constructor ke through dependency inject karta hai.
 *
 * 2. Annotation-Based Dependency Injection:
 *
 *    - Setter Injection mein setter method define karte hain.
 *
 *    - Constructor Injection mein parameterized constructor define karte hain.
 *
 *    - Field Injection mein setter method define karne ki requirement nahi hoti.
 *
 * 3. Java-Based Configuration:
 *
 *    - @Bean method ke parameters ke through dependencies inject kar sakte hain.
 *
 *    - Is approach mein setter method ki requirement nahi hoti,
 *      agar dependency method parameters ke through provide ki gayi hai.
 *
 * 4. Component Scanning:
 *
 *    - Component Scanning sirf annotated classes ko automatically
 *      detect karke Beans ke roop mein register karta hai.
 *
 *    - Setter method ki requirement use kiye gaye DI approach par depend karti hai.
 *
 * ========================================================================
 *
 * IMPORTANT NOTE:
 *
 * 1. Yahan XML-Based Autowiring ka use kiya gaya hai.
 *
 * 2. byType mode mein dependency property ka data type aur matching
 *    Bean ka class type compatible hona chahiye.
 *
 * 3. Agar same type ke multiple matching Beans available hain,
 *    toh byType autowiring ambiguity error de sakta hai.
 *
 * 4. Is program mein same Address Bean class ke 2 Beans (address1
 *    aur address2) define karke ambiguity demonstrate ki gayi hai.
 *
 * 5. Isliye Student Bean ki Address dependency automatically resolve
 *    nahi ho paati aur ApplicationContext initialize karte waqt
 *    NoUniqueBeanDefinitionException aa sakta hai.
 *
 * ========================================================================
 */


import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class P5_DIUsgXmlBasedAutoWiringWithByTypeModeAmbiguityExampleWith2BeansAnd2PropertiesMainApp {	
	

	public static void main(String args[]) {

		ApplicationContext container = new ClassPathXmlApplicationContext(
				"Lec9_Autowiring_Usg_XmlBasedConfigurtn_JavaClassFile_JavaAnnotation/P5_DIUsgXmlBasedAutoWiringWithByTypeModeAmbiguityExampleWith2BeansAnd2PropertiesConfigurationFile.xml");

		P5_StudentBeanClassForDIUsgXmlBasedAutoWiringWithByTypeModeAmbiguityExample studObj1 = container.getBean("studObj",
				P5_StudentBeanClassForDIUsgXmlBasedAutoWiringWithByTypeModeAmbiguityExample.class);
		studObj1.display();

	

	}

}
