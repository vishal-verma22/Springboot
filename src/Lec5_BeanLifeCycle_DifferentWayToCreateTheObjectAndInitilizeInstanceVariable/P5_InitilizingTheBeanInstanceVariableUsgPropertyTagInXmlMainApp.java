package Lec5_BeanLifeCycle_DifferentWayToCreateTheObjectAndInitilizeInstanceVariable;


/*
 * PS:
 * Program to demonstrate Bean Property Initialization
 * using Property Tags in XML-based Configuration.
 *
 * In this program, we are using XML Property Tags to
 * initialize the Bean's instance variables.
 *
 * Spring Container reads the Property Tags from XML
 * and internally calls the corresponding Setter Methods.
 *
 * In this way, Spring assigns values to the instance variables
 * after creating the Bean object.
 * 
 ===================================================================
 * -> Different ways to  initialized Bean objects instance variable ?
 *
 *    a. Using Property Tags:
 *       -> XML file mein Property Tags ka use karke
 *          instance variables ko values assign kar sakte hain.
 *
 *    b. Using Explicit Initialization Methods:
 *
 *       i. Using Custom init() Method:
 *          -> Programmer khud init() method create karta hai.
 *          -> Spring XML ke init-method se is method ko call karta hai.
 *
 *       ii. Using afterPropertiesSet() Method:
 *           -> Ye InitializingBean interface ka method hai.
 *           -> Spring automatically is method ko call karta hai.
 *
 *       iii. Using @PostConstruct Annotation:
 *            -> Is annotation ko method ke upar lagate hain.
 *            -> Spring Bean initialization ke time is method ko call karta hai.
 *            -> Spring 5.3.x mein javax.annotation-api JAR required hai.
 *
 * ============================================================
 * 1. LOADING BEAN DEFINITIONS:
 * ============================================================
 *
 * -> Spring Container reads the XML configuration file.
 * -> It reads the Bean Class, Bean ID and Property Tags.
 *
 * ============================================================
 * 2. BEAN INSTANTIATION:
 * ============================================================
 *
 * -> Spring Container creates the Student Bean object
 *    using the Default Constructor.
 *
 * ============================================================
 * 3. BEAN INITIALIZATION / PROPERTY POPULATION:
 * ============================================================
 *
 * -> Spring reads the Property Tags from XML.
 * -> It calls the corresponding Setter Methods.
 * -> It assigns the given values to instance variables.
 *
 * ============================================================
 */
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class P5_InitilizingTheBeanInstanceVariableUsgPropertyTagInXmlMainApp {

	public static void main(String[] args) {

		ApplicationContext container =new ClassPathXmlApplicationContext("Lec5_BeanLifeCycle_DifferentWayToCreateTheObjectAndInitilizeInstanceVariable/P5_StudentXmlBasedApplicatnConfigForInitilizingTheBeanInstanceVariableUsgPropertyTag.xml");
		
		P5_StudentBeanClass std=(P5_StudentBeanClass)container.getBean("studObj");
		std.display();
	}

}
