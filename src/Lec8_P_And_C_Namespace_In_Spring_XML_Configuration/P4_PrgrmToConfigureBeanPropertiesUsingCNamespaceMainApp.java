package Lec8_P_And_C_Namespace_In_Spring_XML_Configuration;

/*
 * NOTE:
 *  For student bean class we used same P1 i.e  P1_StudentInfoBeanclass.java
 * 
 * PS:
 * Program to demonstrate the configuration of Student Bean properties
 * using P Namespace in Spring XML configuration.
 *
 * NOTE:
 * 1. In this program, we configure simple Student Bean properties
 *    directly as attributes of the <bean> tag using P Namespace.
 *
 * 2. Instead of writing separate <property> tags, we use attributes
 *    like p:name, p:rollNo, p:admissionYear, etc.
 *
 * 3. P Namespace is used for Setter-based Dependency Injection.
 *
 * 4. P Namespace reduces XML configuration code length by avoiding
 *    repetitive <property> tags and makes the configuration shorter
 *    and easier to read.
 *
 * 5. P Namespace is suitable for configuring simple values and
 *    bean references. For collection properties like List and Map,
 *    we can use normal <property> tags with <list> and <map>.
 *
 * 6. The P Namespace is optional. It provides an alternative,
 *    shorter way to configure bean properties in XML.
 *
 * WORKING:
 * 1. Spring Container reads the P Namespace-based XML configuration file.
 * 2. It creates the Student Bean using the specified class.
 * 3. It injects simple property values using P Namespace attributes.
 * 4. For collection properties, Spring uses the <property> and <list>
 *    tags to create and inject the List values.
 * 5. Finally, we retrieve the Student Bean from the Spring Container
 *    and call the displayStudentInfo() method.
 */

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class P4_PrgrmToConfigureBeanPropertiesUsingCNamespaceMainApp {

    public static void main(String args[]) {

        ApplicationContext container = new ClassPathXmlApplicationContext(
                "Lec8_P_And_C_Namespace_In_Spring_XML_Configuration/P2_StudentPNameSpaceBasedConfiguratnFile.xml");

        P1_StudentInfoBeanclass stdObj = container.getBean(
                "studentObj", P1_StudentInfoBeanclass.class);

        stdObj.displayStudentInfo();
    }
}
