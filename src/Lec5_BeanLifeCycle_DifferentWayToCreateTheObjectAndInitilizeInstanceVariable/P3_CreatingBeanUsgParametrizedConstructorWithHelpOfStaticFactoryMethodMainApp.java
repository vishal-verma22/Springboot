package Lec5_BeanLifeCycle_DifferentWayToCreateTheObjectAndInitilizeInstanceVariable;
/*
 * PS:
 * Program to demonstrate Bean Object Creation using
 * No-Argument Constructor with Spring IoC Container.
 *
 * ============================================================
 * BEAN LIFE CYCLE:
 *
 * 1. Loading Bean Definitions
 * 2. Bean Instantiation
 * 3. Bean Initialization
 * 4. Bean Usage
 * 5. Bean Destruction
 *
 *
 * ============================================================
 * 1. LOADING BEAN DEFINITIONS:
 * ============================================================
 *
 * -> Spring Container reads the XML configuration file.
 *
 * -> It reads Bean ID, Class Name and property values.
 *
 * -> It understands how to create and configure Bean objects.
 *
 *
 * ============================================================
 * 2. BEAN INSTANTIATION:
 * ============================================================
 *
 * -> In this phase, Spring Container creates the Bean object.
 *
 * -> Different ways to create Bean objects:
 *
 *    a. Default Constructor OR No-Argument Constructor
 *    b. Parameterized Constructor (can we created with help of static or instance factory method)
 *    c. Static Factory Method
 *    d. Instance Factory Method
 *
 * -> In this program, Spring Container invokes the
 *    No-Argument Constructor defined by the programmer.
 *
 * -> After creating the object, Spring Container calls
 *    Setter Methods to set the instance variable values.
 *
 * ============================================================
 */

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class P3_CreatingBeanUsgParametrizedConstructorWithHelpOfStaticFactoryMethodMainApp {

    public static void main(String args[]) {

        /*
         * 1. LOADING BEAN DEFINITIONS
         *
         * -> Loads and reads the XML configuration file.
         * -> Reads the Bean Definitions from the XML file.
         */

        ApplicationContext container =
                new ClassPathXmlApplicationContext(
                "Lec5_BeanLifeCycle_DifferentWayToCreateTheObjectAndInitilizeInstanceVariable/P2_StudentXmlBasedApplicationConfiguration.xml");


        /*
         * 2. BEAN INSTANTIATION
         *
         * -> Spring Container invokes the No-Argument
         *    Constructor and creates the Student Bean object.
         *
         * -> Setter Methods are called to set instance values.
         */

        // Retrieving Student Bean from Spring Container
        P2_StudentBeanClassCreatingObjectUsgNoArgumentConstructor stud =
                (P2_StudentBeanClassCreatingObjectUsgNoArgumentConstructor)
                container.getBean("studObj");


        /*
         * 4. BEAN USAGE
         *
         * -> Using the Bean by calling its display() method.
         */

        stud.display();

    }

}
