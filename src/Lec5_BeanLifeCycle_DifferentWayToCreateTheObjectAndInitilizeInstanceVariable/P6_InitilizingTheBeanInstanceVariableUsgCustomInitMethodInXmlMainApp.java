package Lec5_BeanLifeCycle_DifferentWayToCreateTheObjectAndInitilizeInstanceVariable;

/*
 * PS:
 * Program to demonstrate Bean Instance Variable Initialization
 * using Custom init() Method in XML-based Configuration.
 *
 * In this program, we are using a Custom init() Method
 * to initialize the Bean's instance variables.
 *
 * We create our own initialization method inside the Bean class.
 * We configure this method in XML using the init-method attribute.
 *
 * Spring Container automatically calls this method after
 * creating the Bean object and setting its properties.
 * 
 * NOTE
    init() method call karta hai, taaki programmer 
	property values set hone ke baad additional initialization ya modification kar sake.
===================================================================

 * IMPORTANT:Where to create custom init method
 * 
 * ->Recommended in same bean class those object instance varaiable is to initilize.
 * -> XML ke class attribute mein hum jis class ka path provide karte hain,
 *    Spring usi class ka object create karta hai.
 *
 * -> Object Creation aur Property Population ke baad Spring,
 *    init-method mein diye gaye method ko usi object par call karta hai.
 *
 * -> Agar init() method kisi separate class mein banayenge,
 *    toh Spring ko us class ka path aur object ka reference
 *    kaise milega?
 *
 * -> Isliye custom init() method usi Bean class ke andar
 *    create karna chahiye, jiska path XML ke class attribute
 *    mein provide kiya hai.
 
 * ============================================================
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
 *Execution Flow:
	Object Creation → Setter Methods → Custom init() Method → Bean Usage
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
 * -> Spring XML Property Tags ko read karta hai.
 * -> Corresponding Setter Methods ko call karta hai.
 * -> Instance variables mein given values assign karta hai.
 *
 * ============================================================
 * 4. BEAN INITIALIZATION:
 * ============================================================
 *
 * -> Property values set hone ke baad Spring Custom init() Method call karta hai.
 * -> Is method mein hum additional initialization logic likh sakte hain.
 * -> In this program, init() method instance variables ko new values assign karta hai.
 *
 * ============================================================
 */ 
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class P6_InitilizingTheBeanInstanceVariableUsgCustomInitMethodInXmlMainApp {
	public static void main(String[] args) {

	    /*
	     * 1. LOADING BEAN DEFINITIONS
	     *
	     * -> Loads and reads the XML configuration file.
	     * -> Reads Bean Definition and initialization method details.
	     */

	    ApplicationContext container =
	            new ClassPathXmlApplicationContext(
	            "Lec5_BeanLifeCycle_DifferentWayToCreateTheObjectAndInitilizeInstanceVariable/P6_StudentXmlBasedApplicatnConfigForInitilizingTheBeanInstanceVaribleUsgCustomInitMethod.xml");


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

	    P6_StudentBeanClassAndCreatedCustomInitMethod std =
	            (P6_StudentBeanClassAndCreatedCustomInitMethod)
	            container.getBean("studObj");

	    std.display();
	}

}
