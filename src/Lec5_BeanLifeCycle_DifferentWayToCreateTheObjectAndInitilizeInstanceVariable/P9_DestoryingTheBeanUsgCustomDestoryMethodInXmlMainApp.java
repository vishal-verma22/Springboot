package Lec5_BeanLifeCycle_DifferentWayToCreateTheObjectAndInitilizeInstanceVariable;

/*
 * PS:
 * Program to demonstrate Bean Destruction
 * using Custom destroy() Method in XML-based Configuration.
 *
 * ============================================================
 * 5. DIFFERENT WAYS TO DESTROY THE BEAN:
 * ============================================================
 *
 * -> Is phase mein Spring Container Bean ko destroy karta hai.
 *
 * -> Bean destroy hone se pehle hum cleanup logic execute kar sakte hain.
 *
 * -> How are Bean objects destroyed?
 *
 *    i. Using Custom destroy() Method:
 *       -> Programmer khud destruction method create karta hai.
 *       -> Spring XML ke destroy-method attribute ki help se
 *          automatically is method ko call karta hai.
 *
 *    ii. Using destroy() Method of DisposableBean Interface:
 *        -> Ye DisposableBean interface ka predefined method hai.
 *        -> Bean class ko DisposableBean interface implement karna padta hai.
 *        -> Spring automatically destroy() method call karta hai.
 *
 *    iii. Using @PreDestroy Annotation:
 *         -> Is annotation ko destruction method ke upar lagate hain.
 *         -> Spring Bean destroy hone se pehle automatically
 *            is method ko call karta hai.
 *         -> Spring 5.3.x mein javax.annotation-api JAR required hai.
 *
 * ============================================================
 * IMPORTANT: Custom Destruction Method
 * ============================================================
 *
 * -> Programmer khud destruction method create karta hai.
 *
 * -> Method ka name hum apni choice ke according rakh sakte hain.
 *
 * -> XML ke destroy-method attribute mein same method name
 *    provide karna hota hai.
 *
 * -> Is method mein cleanup logic likh sakte hain.
 *
 * -> Spring Container close hone par Singleton Bean ka
 *    configured destroy method automatically call hota hai.
 *
 * -> Prototype Bean ke liye Spring automatically
 *    destroy method call nahi karta.
 *
 * ============================================================
 * Execution Flow:
 *
 * Bean Usage → Container Close → Custom destroy() Method
 *
 * ============================================================
 */
import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class P9_DestoryingTheBeanUsgCustomDestoryMethodInXmlMainApp {
	public static void main(String[] args) {

		/*
		 * 1. LOADING BEAN DEFINITIONS
		 *
		 * -> Spring Container XML configuration file read karta hai. -> Bean Class,
		 * Bean Name, init-method aur destroy-method ki details read karta hai.
		 */
		AbstractApplicationContext container = new ClassPathXmlApplicationContext(
				"Lec5_BeanLifeCycle_DifferentWayToCreateTheObjectAndInitilizeInstanceVariable/P9_StudentXmlBasedApplicatnConfigForDestoryingTheBeanUsgCustomDestoryMethod.xml");

		/*
		 * 2. BEAN INSTANTIATION
		 *
		 * -> Spring Student Bean object create karta hai. -> Default Constructor invoke
		 * hota hai.
		 *
		 * 3. PROPERTY POPULATION
		 *
		 * -> Agar XML mein Property Tags configured hain, toh Spring corresponding
		 * Setter Methods call karta hai. -> Instance variables mein given values assign
		 * karta hai.
		 *
		 * 4. BEAN INITIALIZATION
		 *
		 * -> Property Population complete hone ke baad Spring automatically configured
		 * Custom init() Method call karta hai.
		 */

		/*
		 * 5. BEAN USAGE
		 *
		 * -> getBean() method ki help se Student Bean retrieve karte hain. -> display()
		 * method call karke Student details display karte hain.
		 */

		P9_StudentBeanClassAndCreatedCustomDestoryMethod std = (P9_StudentBeanClassAndCreatedCustomDestoryMethod) container
				.getBean("studObj");

		std.display();

		/*
		 * 6. BEAN DESTRUCTION
		 *
		 * -> close() method Spring Container ko close karta hai. -> Container close
		 * hone par Spring automatically configured Custom destroy() Method call karta
		 * hai. -> Is method mein cleanup logic execute hota hai.
		 */

		P9_StudentBeanClassAndCreatedCustomDestoryMethod std = (P9_StudentBeanClassAndCreatedCustomDestoryMethod) container
				.getBean("studObj");

		std.display();

		/*
		 * 6. BEAN DESTRUCTION
		 *
		 * -> close() method Spring Container ko close karta hai. -> Container close
		 * hone par Spring automatically configured Custom destroy() Method call karta
		 * hai. -> Is method mein cleanup logic execute hota hai.
		 */

		container.close();
	}

}
