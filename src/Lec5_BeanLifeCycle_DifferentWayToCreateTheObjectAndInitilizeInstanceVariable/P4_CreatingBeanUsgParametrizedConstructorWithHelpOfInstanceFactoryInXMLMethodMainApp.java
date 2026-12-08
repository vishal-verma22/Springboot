
package Lec5_BeanLifeCycle_DifferentWayToCreateTheObjectAndInitilizeInstanceVariable;
/*
 * PS:
 * Program to demonstrate Bean Object Creation using
 * Parameterized Constructor with Instance Factory Method.
 *
 * In this program, we are using XML-based configuration.
 *
 * An Instance Factory Method is a non-static method.
 * So, we need an object of the Factory Class to call this method.
 *
 * Spring Container first creates the Factory Class object.
 * Then it calls the Instance Factory Method using that object.
 *
 * The Instance Factory Method internally calls the Parameterized
 * Constructor, creates the Student object and returns it to Spring Container.
 *
 * ============================================================
 * 1. LOADING BEAN DEFINITIONS:
 * ============================================================
 *
 * -> Spring Container reads the XML configuration file.
 * -> It reads the Factory Class, Factory Bean ID and Factory Method.
 *
 * ============================================================
 * 2. BEAN INSTANTIATION:
 * ============================================================
 *
 * -> Spring first creates the Factory Class object.
 * -> Then it calls the Instance Factory Method.
 * -> The Factory Method calls the Parameterized Constructor.
 * -> In this program, the constructor receives value 20.
 * -> The created Student object is returned to Spring Container.
 *
 * ============================================================
 */

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class P4_CreatingBeanUsgParametrizedConstructorWithHelpOfInstanceFactoryInXMLMethodMainApp {

    public static void main(String args[]) {

        /*
         * 1. LOADING BEAN DEFINITIONS
         *
         * -> Loads and reads the XML configuration file.
         * -> Reads Bean Definitions from the XML file.
         */

        ApplicationContext container =
                new ClassPathXmlApplicationContext(
                "Lec5_BeanLifeCycle_DifferentWayToCreateTheObjectAndInitilizeInstanceVariable/P4_StudentXmlBasedApplicationConfiguration.xml");


        /*
         * 2. BEAN INSTANTIATION
         *
         * -> Spring calls the Static Factory Method.
         * -> Factory Method creates and returns the Bean object.
         */

        // Retrieving Student Bean from Spring Container
        P4_StudentBeanClassCreatingObjectUsgParametrizedConstrWithHelpOfInstanceFactoryMethodInXML stud =
                (P4_StudentBeanClassCreatingObjectUsgParametrizedConstrWithHelpOfInstanceFactoryMethodInXML)
                container.getBean("studObj");


        /*
         * 4. BEAN USAGE
         *
         * -> Calling display() method to use the Bean.
         */

        stud.display();

    }

}
