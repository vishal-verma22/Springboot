package Lec5_BeanLifeCycle_DifferentWayToCreateTheObjectAndInitilizeInstanceVariable;
/*
 * PS:
 * Program to demonstrate Bean Initialization using @PostConstruct
 * and Bean Destruction using @PreDestroy Annotation.
 *
 * In this program, we are using @PostConstruct and @PreDestroy
 * annotations to manage Bean Lifecycle.
 *
 * -> @PostConstruct method automatically executes after Property Population.
 * -> @PreDestroy method automatically executes before Singleton Bean destruction.
 *
 * ============================================================
 * 1. LOADING BEAN DEFINITIONS:
 * ============================================================
 *
 * -> Spring Container XML configuration file read karta hai.
 * -> Bean Class, Bean Name aur annotation configuration details read karta hai.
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
 * -> Spring automatically @PostConstruct annotated method call karta hai.
 * -> Ye method Property Population complete hone ke baad execute hota hai.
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
 * -> container.close() se Spring Container close hota hai.
 * -> Spring automatically @PreDestroy annotated method call karta hai.
 * -> Is method mein cleanup logic execute hota hai.
 *
 * ============================================================
 * Execution Flow:
 *
 * Object Creation → Property Population (if configured)
 * → @PostConstruct → Bean Usage
 * → Container Close → @PreDestroy
 *
 * ============================================================
 */

import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class P11_DestoryingTheBeanUsgPreDestoryAnnotationMainApp {
	public static void main(String[] args) {

		/*
		 * 1. LOADING BEAN DEFINITIONS
		 *
		 * -> Loads and reads the XML configuration file. -> Reads Bean Definition and
		 * initialization method details.
		 */

		AbstractApplicationContext container = new ClassPathXmlApplicationContext(
				"Lec5_BeanLifeCycle_DifferentWayToCreateTheObjectAndInitilizeInstanceVariable/P11_StudentXmlBasedApplicatnConfigForDestoryingTheBeanUsgDestoryMethod.xml");
		/*
		 * 2. BEAN INSTANTIATION
		 *
		 * -> Spring Student Bean object create karta hai. -> Default Constructor invoke
		 * hota hai.
		 *
		 * 3. PROPERTY POPULATION
		 *
		 * -> Agar XML mein Property Tags configured hain, toh Spring corresponding
		 * Setter Methods call karta hai.
		 *
		 * 4. BEAN INITIALIZATION
		 *
		 * -> Spring automatically @PostConstruct annotated method call karta hai.
		 */
		
		/*
		 * 5. BEAN USAGE
		 *
		 * -> Retrieving Student Bean from Spring Container. -> Calling display() method
		 * to display Student details.
		 */

		P11_StudentBeanClassAndCreatedPreDestoryAnnotation std = (P11_StudentBeanClassAndCreatedPreDestoryAnnotation) container
				.getBean("studObj");

		std.display();
		/*
		 * 6. BEAN DESTRUCTION
		 *
		 * -> close() method Spring Container ko close karta hai. -> Container close
		 * hone par Spring automatically
		 * 
		 * @PreDestroy annotated method call karta hai. -> Is method mein cleanup logic
		 * execute hota hai.
		 */

		container.close();
	}

}
