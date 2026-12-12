package Lec8_P_And_C_Namespace_In_Spring_XML_Configuration;
/*
 * PS:
 * Program to demonstrate the configuration of Student Bean properties
 * using the <property> tag in XML configuration
 * without using the P Namespace.
 *
 * NOTE:
 * 1. In this program, we configure all the properties of the Student
 *    Bean using the <property> tag with the name and value attributes.
 *
 * 2. For collection properties like List<Integer> and List<String>,
 *    we use the <list> and <value> tags to configure multiple values.
 *
 * 3. We can also configure properties using the P Namespace
 *    (p-namespace) in Spring XML configuration.
 *
 * 4. The P Namespace allows us to configure bean properties directly
 *    as attributes of the <bean> tag instead of writing separate
 *    <property> tags.
 *
 * 5. Using the P Namespace reduces XML code length, avoids repetitive
 *    <property> tags and makes the XML configuration shorter and
 *    easier to read.
 *
 * 6. Similarly, the C Namespace (c-namespace) is used to configure
 *    constructor arguments directly as attributes of the <bean> tag
 *    instead of writing separate <constructor-arg> tags.
 *
 * 7. Both P and C Namespaces are optional. They provide a shorter
 *    way to configure properties and constructor arguments in XML.
 *
 * WORKING:
 * 1. Spring Container reads the XML configuration file.
 * 2. It creates the Student Bean using the specified class.
 * 3. It injects the configured values into the corresponding
 *    properties using Setter-based Dependency Injection.
 * 4. For collection properties, Spring creates the List and
 *    injects all the configured elements into it.
 */


import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class P1_PrgmWithout_PNameSpaceMainApp {

	public static void main(String args[]) {

		ApplicationContext conatiner = new ClassPathXmlApplicationContext(
				"Lec8_P_And_C_Namespace_In_Spring_XML_Configuration/P1_StudentXmlBasedConfigurtnFile.xml");

		P1_StudentInfoBeanclass stdObj = conatiner.getBean("studentObj", P1_StudentInfoBeanclass.class);
		stdObj.displayStudentInfo();
	}

}
