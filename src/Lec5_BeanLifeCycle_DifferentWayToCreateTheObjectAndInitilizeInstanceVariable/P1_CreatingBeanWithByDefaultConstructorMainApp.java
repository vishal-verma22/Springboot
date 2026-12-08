
package Lec5_BeanLifeCycle_DifferentWayToCreateTheObjectAndInitilizeInstanceVariable;

/*
 * ============================================================
 * PS:
 * Program to demonstrate Bean Object Creation using
 * Default Constructor with Spring IoC Container.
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
 * -> Bean Definitions are the configurations that define
 *    how Bean objects should be created and managed.
 *
 * -> It includes information about Bean Class, Bean ID,
 *    Properties, Dependencies and other configurations.
 *
 * -> Spring Container reads and processes the XML
 *    configuration file to load Bean Definitions.
 *
 * -> Bean Definitions can also be provided using
 *    Annotation-based and Java-based Configuration.
 *
 * ============================================================
 * 2. BEAN INSTANTIATION:
 * ============================================================
 *
 * -> Instantiation is the process of creating an instance
 *    (object) of a Bean by the Spring IoC Container.
 *
 * -> Different Ways to Create Bean Objects:
 *
 *    a. Using Default Constructor OR No-Argument Constructor
 *    b. Using Parameterized Constructor
 *    c. Using Static Factory Method
 *    d. Using Instance Factory Method
 *
 * -> In this program, Spring Container creates the Student
 *    Bean object by invoking its Default Constructor.
 *
 * -> After object creation, Spring Container initializes
 *    the instance variables using Setter Injection.
 *
 * ============================================================
 */

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class P1_CreatingBeanWithByDefaultConstructorMainApp {

    public static void main(String args[]) {

        /*
         * =====================================================
         * 1. LOADING BEAN DEFINITIONS
         * =====================================================
         *
         * -> ClassPathXmlApplicationContext loads and reads
         *    the XML configuration file.
         *
         * -> Spring Container reads the Bean Definitions
         *    available in the XML configuration file.
         *
         * -> It understands how Bean objects should be
         *    created and configured.
         *
         * -> During container initialization, Singleton
         *    Beans are normally instantiated as well.
         */

        ApplicationContext container =
                new ClassPathXmlApplicationContext(
                "Lec5_BeanLifeCycle_DifferentWayToCreateTheObjectAndInitilizeInstanceVariable/P1_StudentXmlBasedApplicationConfiguration.xml");


        /*
         * =====================================================
         * 2. BEAN INSTANTIATION
         * =====================================================
         *
         * -> Spring Container creates the Student Bean object
         *    by invoking its Default Constructor.
         *
         * -> Setter Injection is used to initialize the
         *    instance variables with configured values.
         *
         * Note:
         * Default Singleton Bean is already created during
         * container initialization in this example.
         */

        // Retrieving Student Bean from Spring Container
        P1_StudentBeanClassCreatingObjectWithByDefaultConstructor stud =
                (P1_StudentBeanClassCreatingObjectWithByDefaultConstructor)
                container.getBean("studObj");


        /*
         * =====================================================
         * 4. BEAN USAGE
         * =====================================================
         *
         * -> Bean is retrieved from Spring Container.
         * -> Calling display() method to use the Bean.
         */

        stud.display();

    }
}
