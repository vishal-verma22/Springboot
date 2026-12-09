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
