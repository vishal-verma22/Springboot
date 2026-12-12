package Lec8_P_And_C_Namespace_In_Spring_XML_Configuration;

/*
 * PS:
 * Program to demonstrate the configuration of Student Bean properties
 * using C Namespace in Spring XML configuration.
 *
 * NOTE:
 * 
 
 * 1. Constructor arguments ko configure karte waqt name attribute
 *    use karne par XML mein arguments ka sequence constructor ke
 *    parameter sequence se different ho sakta hai.
 *
 * 2. Spring parameter name ke basis par corresponding argument ko
 *    identify karta hai, na ki uski position ke basis par.
 *
 * 3. Iske liye constructor parameter names ka metadata available
 *    hona zaroori hai.
 *========================================================================
 * 1. In this program, we configure Student Bean constructor arguments
 *    directly as attributes of the <bean> tag using C Namespace.
 *
 * 2. Instead of writing separate <constructor-arg> tags, we use
 *    attributes like c:name, c:rollNo, etc.
 *
 * 3. C Namespace is used for Constructor-based Dependency Injection.
 *
 * 4. C Namespace reduces XML configuration code length by avoiding
 *    repetitive <constructor-arg> tags and makes the configuration
 *    shorter and easier to read.
 *
 * 5. For collection arguments like List and Map, we can use normal
 *    <constructor-arg> tags with <list> and <map>.
 *
 * 6. The C Namespace is optional. It provides an alternative,
 *    shorter way to configure constructor arguments in XML.
 *
 * 7. One disadvantage of using normal <constructor-arg> tags is that
 *    we need to write them repeatedly for each constructor argument.
 *    C Namespace helps reduce this repetitive code.
 *
 * WORKING:
 * 1. Spring Container reads the C Namespace-based XML configuration file.
 * 2. It creates the Student Bean by calling its parameterized constructor.
 * 3. It passes simple values using C Namespace attributes.
 * 4. For collection arguments, Spring uses <constructor-arg> and <list>
 *    tags to create and pass the List values.
 * 5. The constructor initializes all the instance variables
 *    using the received arguments.
 * 6. Finally, we retrieve the Student Bean from the Spring Container
 *    and call the displayStudentInfo() method.
 */


import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class P4_PrgrmToConfigureBeanPropertiesUsingCNamespaceMainApp {

    public static void main(String args[]) {

        ApplicationContext container = new ClassPathXmlApplicationContext(
                "Lec8_P_And_C_Namespace_In_Spring_XML_Configuration/P4_StudentCNameSpaceBasedConfiguratnFile.xml");

        P4_StudentInfoBeanclass  stdObj = container.getBean(
                "studentObj", P4_StudentInfoBeanclass .class);

        stdObj.displayStudentInfo();
    }
}
