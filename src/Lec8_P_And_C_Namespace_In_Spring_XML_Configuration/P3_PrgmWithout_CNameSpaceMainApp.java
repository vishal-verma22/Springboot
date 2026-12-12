package Lec8_P_And_C_Namespace_In_Spring_XML_Configuration;
/*
 * PS:
 * Program to demonstrate the configuration of Student Bean properties
 * using the <constructor-arg> tag in Spring XML configuration
 * without using the C Namespace.
 *
 * NOTE:
 * 1. In this program, we configure Student Bean properties by passing
 *    values through the <constructor-arg> tag.
 *
 * 2. We use the <constructor-arg> tag to pass property values to the
 *    parameterized constructor of the Student Bean class.
 *
 * 3. For collection properties like List<Integer> and List<String>,
 *    we use the <list> and <value> tags inside the <constructor-arg> tag.
 *
 * 4. We can also configure constructor arguments using the C Namespace
 *    (c-namespace) in Spring XML configuration.
 *
 * 5. The C Namespace allows us to configure constructor arguments
 *    directly as attributes of the <bean> tag instead of writing
 *    separate <constructor-arg> tags.
 *
 * 6. Using the C Namespace reduces XML code length, avoids repetitive
 *    <constructor-arg> tags and makes XML configuration shorter
 *    and easier to read.
 *
 * 7. Both <constructor-arg> tags and C Namespace are optional ways
 *    to configure constructor arguments in Spring XML.
 *    
 *8. One disadvantage of using the <constructor-arg> tag is that
 *    we need to write it repeatedly for each constructor argument,
 *    which makes the XML configuration lengthy.
 *
 *9. To reduce this repetitive code, we can use the C Namespace
 *     in Spring XML configuration.
 * WORKING:
 * 1. Spring Container reads the XML configuration file.
 * 2. It creates the Student Bean by calling its parameterized constructor.
 * 3. It passes the configured values to the constructor.
 * 4. The constructor initializes all the instance variables
 *    using the received values.
 * 5. Finally, we retrieve the Student Bean from the Spring Container
 *    and call the displayStudentInfo() method.
 */

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class P3_PrgmWithout_CNameSpaceMainApp {

	public static void main(String args[]) {

		ApplicationContext conatiner = new ClassPathXmlApplicationContext(
				"Lec8_P_And_C_Namespace_In_Spring_XML_Configuration/P3_StudentXmlBasedConfigurtnFile.xml");

		P3_StudentInfoBeanclass stdObj = conatiner.getBean("studentObj", P3_StudentInfoBeanclass.class);
		stdObj.displayStudentInfo();
	}

}
