package Lec5_BeanLifeCycle_DifferentWayToCreateTheObjectAndInitilizeInstanceVariable;
/*
 * PS:
 * Program to demonstrate Bean Instance Variable Initialization
 * using afterPropertiesSet() Method .
 *
 * In this program, we are implementing the InitializingBean interface.
 *
 * This interface provides the afterPropertiesSet() method,
 * which is automatically called by Spring Container after
 * Bean Object Creation and Property Population.
 *
 * We override this method to initialize the Bean's instance variables.
 *
 * NOTE:
 * Programmer ko khud method call karne ki zaroorat nahi hoti.
 * Spring Container automatically afterPropertiesSet() method call karta hai.
 *
 * ============================================================
 * IMPORTANT: afterPropertiesSet() Method
 * ============================================================
 *
 * -> afterPropertiesSet() method InitializingBean interface ka method hai.
 *
 * -> Is method ko use karne ke liye Bean class ko
 *    InitializingBean interface implement karna padta hai.
 *
 * -> Is method ka name fixed hai. Hum ise rename nahi kar sakte.
 *
 * -> Spring automatically is method ko call karta hai.
 *
 * -> Ye method Property Population complete hone ke baad execute hota hai.
 *
 * ============================================================
 * Execution Flow:
 *
 * Object Creation → Setter Methods (if configured) → afterPropertiesSet() → Bean Usage
 *
 ============================================================
 * Different ways to initialize Bean objects:
 * ============================================================
 *
 * a. Using Property Tags:
 *    -> XML Property Tags se instance variables ko values assign kar sakte hain.
 *
 * b. Using Explicit Initialization Methods:
 *
 *    i. Custom init() Method:
 *       -> Programmer khud initialization method create karta hai.
 *       -> Spring XML ke init-method se is method ko call karta hai.
 *
 *    ii. afterPropertiesSet() Method:
 *        -> Ye InitializingBean interface ka method hai.
 *        -> Spring automatically is method ko call karta hai.
 *
 *    iii. @PostConstruct Annotation:
 *         -> Is annotation ko initialization method ke upar lagate hain.
 *         -> Spring Bean initialization ke time is method ko call karta hai.
 *         -> Spring 5.3.x mein javax.annotation-api JAR required hai.
 
 * ============================================================
 * 1. LOADING BEAN DEFINITIONS:
 * ============================================================
 *
 * -> Spring Container XML configuration file read karta hai.
 * -> Bean Class, Bean ID, Property Tags aur init-method ko read karta hai.
 *
 * ============================================================
 * 2. BEAN INSTANTIATION:
 * ============================================================
 *
 * -> Spring Container Default Constructor se Student Bean object create karta hai.
 *
 * ============================================================
 * 3. PROPERTY POPULATION:
 * ============================================================
 *
 *-> Agar XML mein Property Tags configured hain,
 *   toh Spring corresponding Setter Methods call karta hai.
 *-> Instance variables mein given values assign karta hai.
 *
 * ============================================================
 * 4. BEAN INITIALIZATION:
 * ============================================================
 *
 * -> Property Population complete hone ke baad Spring
 *    automatically afterPropertiesSet() method call karta hai.
 *-> Is method mein hum additional initialization logic likh sakte hain.
  -> In this program, afterPropertiesSet() method instance variables
     ko new values assign karta hai.
 * ============================================================
 */ 
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class P7_InitilizingTheBeanInstanceVariableUsgAfterPropertiesSetMethodMainApp {
	public static void main(String[] args) {

	    /*
	     * 1. LOADING BEAN DEFINITIONS
	     *
	     * -> Loads and reads the XML configuration file.
	     * -> Reads Bean Definition and initialization method details.
	     */

	    ApplicationContext container =
	            new ClassPathXmlApplicationContext(
	            "Lec5_BeanLifeCycle_DifferentWayToCreateTheObjectAndInitilizeInstanceVariable/P7_StudentXmlBasedApplicatnConfigForInitilizingTheBeanInstanceVaribleUsgAfterPropertiesSetMethod.xml");


	    /*
	     * 2. BEAN INSTANTIATION
	     *
	     * -> Spring creates the Student Bean object.
	     * -> Default Constructor is invoked.
	     *
	     * 3. PROPERTY POPULATION
	     *
	     * -> Spring calls Setter Methods using XML Property Tags.
	     *
	     * 4. BEAN INITIALIZATION
	     *
	     * -> Spring automatically calls the configured Custom init() Method.
	     */


	    /*
	     * 5. BEAN USAGE
	     *
	     * -> Retrieving Student Bean from Spring Container.
	     * -> Calling display() method to display Student details.
	     */

	    P7_StudentBeanClassAndCreatedafterPropertiesSetMethod std =
	            (P7_StudentBeanClassAndCreatedafterPropertiesSetMethod)
	            container.getBean("studObj");

	    std.display();
	}

}
