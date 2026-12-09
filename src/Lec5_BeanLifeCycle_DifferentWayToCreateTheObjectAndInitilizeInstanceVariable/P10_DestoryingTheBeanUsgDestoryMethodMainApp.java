package Lec5_BeanLifeCycle_DifferentWayToCreateTheObjectAndInitilizeInstanceVariable;
/*
 * PS:
 * Program to demonstrate Bean Initialization using afterPropertiesSet()
 * and Bean Destruction using destroy() Method.
 *========================================================================
 * In this program, we are implementing InitializingBean and
 * DisposableBean interfaces.
 *
 * InitializingBean:
 * -> Provides afterPropertiesSet() method.
 * -> Spring automatically calls this method after Property Population.
 *
 * DisposableBean:
 * -> Provides destroy() method.
 * -> Spring automatically calls this method when the
 *    Singleton Bean is destroyed during Container shutdown.
 *
 * NOTE:
 * -> Programmer ko khud in methods ko call karne ki zaroorat nahi hoti.
 * -> Spring Container automatically dono methods ko call karta hai.
 *
 * ============================================================
 * DIFFERENT WAYS TO DESTROY THE BEAN:
 * ============================================================
 *
 * i. Custom destroy() Method:
 *    -> Programmer khud destruction method create karta hai.
 *    -> XML ke destroy-method attribute mein method name provide karte hain.
 *
 * ii. Using DisposableBean Interface:
 *     -> Ye interface predefined destroy() method provide karta hai.
 *     -> Bean class ko DisposableBean interface implement karna padta hai.
 *     -> Spring automatically destroy() method call karta hai.
 *
 * iii. Using @PreDestroy Annotation:
 *      -> Is annotation ko destruction method ke upar lagate hain.
 *      -> Spring automatically Bean destruction se pehle is method ko call karta hai.
 *
 * ============================================================
 * 1. LOADING BEAN DEFINITIONS:
 * ============================================================
 *
 * -> Spring Container XML configuration file read karta hai.
 * -> Bean Class, Bean Name aur other Bean configuration details read karta hai.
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
 * -> Agar XML mein Property Tags configured hain,
 *    toh Spring corresponding Setter Methods call karta hai.
 *
 * ============================================================
 * 4. BEAN INITIALIZATION:
 * ============================================================
 *
 * -> Property Population complete hone ke baad Spring automatically
 *    afterPropertiesSet() method call karta hai.
 * -> Is method mein additional initialization logic likh sakte hain.
 *
 * ============================================================
 * 5. BEAN USAGE:
 * ============================================================
 *
 * -> getBean() method ki help se Bean retrieve karte hain.
 * -> display() method call karke Student details display karte hain.
 *
 * ============================================================
 * 6. BEAN DESTRUCTION:
 * ============================================================
 *
 * -> Container close hone par Spring automatically destroy() method call karta hai.
 * -> Is method mein cleanup logic execute kar sakte hain.
 *
 * ============================================================
 * Execution Flow:
 *
 * Object Creation → Property Population (if configured)
 * → afterPropertiesSet() → Bean Usage
 * → Container Close → destroy()
 *
 * ============================================================
 */
import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class P10_DestoryingTheBeanUsgDestoryMethodMainApp {
	public static void main(String[] args) {
		/*
		 * 1. LOADING BEAN DEFINITIONS
		 *
		 * -> Spring Container XML configuration file read karta hai.
		 * -> Bean Class, Bean Name aur other Bean configuration details read karta hai.
		 */
		
	    AbstractApplicationContext container =
	            new ClassPathXmlApplicationContext(
	            "Lec5_BeanLifeCycle_DifferentWayToCreateTheObjectAndInitilizeInstanceVariable/P10_StudentXmlBasedApplicatnConfigForDestoryingTheBeanUsgDestoryMethod.xml");


	    /*
	     * 2. BEAN INSTANTIATION
	     *
	     * -> Spring Student Bean object create karta hai.
	     * -> Default Constructor invoke hota hai.
	     *
	     * 3. PROPERTY POPULATION
	     *
	     * -> Agar XML mein Property Tags configured hain,
	     *    toh Spring corresponding Setter Methods call karta hai.
	     *
	     * 4. BEAN INITIALIZATION
	     *
	     * -> Property Population complete hone ke baad Spring automatically
	     *    afterPropertiesSet() method call karta hai.
	     */

	    /*
	     * 5. BEAN USAGE
	     *
	     * -> Retrieving Student Bean from Spring Container.
	     * -> Calling display() method to display Student details.
	     */

	    P10_StudentBeanClassAndCreatedDestoryMethod std =
	            (P10_StudentBeanClassAndCreatedDestoryMethod)
	            container.getBean("studObj");

	    std.display();
	    
	    /*
	     * 6. BEAN DESTRUCTION
	     *
	     * -> close() method Spring Container ko close karta hai.
	     * -> Container close hone par Spring automatically
	     *    DisposableBean interface ka destroy() method call karta hai.
	     * -> Is method mein cleanup logic execute hota hai.
	     */

	    container.close();
	    container.close();
	}

}
