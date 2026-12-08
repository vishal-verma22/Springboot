
package Lec5_BeanLifeCycle_DifferentWayToCreateTheObjectAndInitilizeInstanceVariable;

/*
 * PS:
 * Program to demonstrate Bean Object Creation using
 * Parameterized Constructor with Static Factory Method.
 *==========================================================
 * In this program, we are using XML-based configuration.
 *
 * To create an object using a Parameterized Constructor,
 * we can use Constructor Injection or Factory Methods.
 *
 * In this program, we are using a Static Factory Method
 * because it contains the object creation logic.
 *
 * The Static Factory Method internally calls the Parameterized
 * Constructor, creates the object and returns it to Spring Container.
 *
 * We can also create a Bean using a Parameterized Constructor
 * directly with Java-based Configuration using the @Bean annotation.
 
 * ============================================================
 * 1. LOADING BEAN DEFINITIONS:
 * ============================================================
 *
 * -> Spring Container reads the XML configuration file.
 * -> It reads the Bean ID, Class Name and Factory Method.
 *
 * ============================================================
 * 2. BEAN INSTANTIATION:
 * ============================================================
 *
 * -> Spring Container calls the Static Factory Method
 *    to create the Bean object.
 *
 * -> Static Factory Method creates an object by calling
 *    the Parameterized Constructor.
 *
 * -> In this program, the constructor receives value 10.
 *
 * ============================================================
 */

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class P3_CreatingBeanUsgParametrizedConstructorWithHelpOfStaticFactoryMethodInXMLMainApp {

    public static void main(String args[]) {

        /*
         * 1. LOADING BEAN DEFINITIONS
         *
         * -> Loads and reads the XML configuration file.
         * -> Reads Bean Definitions from the XML file.
         */

        ApplicationContext container =
                new ClassPathXmlApplicationContext(
                "Lec5_BeanLifeCycle_DifferentWayToCreateTheObjectAndInitilizeInstanceVariable/P3_StudentXmlBasedApplicationConfiguration.xml");


        /*
         * 2. BEAN INSTANTIATION
         *
         * -> Spring calls the Static Factory Method.
         * -> Factory Method creates and returns the Bean object.
         */

        // Retrieving Student Bean from Spring Container
        P3_StudentBeanClassCreatingObjectUsgParametrizedConstrWithHelpOfStaticFactoryMethodInXML stud =
                (P3_StudentBeanClassCreatingObjectUsgParametrizedConstrWithHelpOfStaticFactoryMethodInXML)
                container.getBean("studObj");


        /*
         * 4. BEAN USAGE
         *
         * -> Calling display() method to use the Bean.
         */

        stud.display();

    }

}
