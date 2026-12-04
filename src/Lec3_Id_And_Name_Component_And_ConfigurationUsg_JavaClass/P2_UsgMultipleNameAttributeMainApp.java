package Lec3_Id_And_Name_Component_And_ConfigurationUsg_JavaClass;

/*
PS:
 =>Demonstrating Multiple Name Attribute Values in XML Resource File

=>The name attribute is more flexible than the id attribute
 because it allows us to assign multiple names (aliases) to a
 single Spring bean(object), whereas the id attribute provides only one
 unique identifier for a bean
 
*
* Create a Spring application using XML-based configuration and
* ApplicationContext to understand the use of multiple names in
* the name attribute of the bean tag.
*
* We can retrieve the same bean object using any one of the
* names provided in the name attribute.
*
*
* For the first bean, provide multiple names such as
* "studObj1 studObj2 studObj3" using the name attribute.
*
* For the second bean, provide multiple names such as
* "studObj4 studObj5" using the name attribute.
*
*/

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class P2_UsgMultipleNameAttributeMainApp {

	public static void main(String args[]) {

		ApplicationContext container = new ClassPathXmlApplicationContext(
				"Lec3_Id_And_Name_Component_And_ConfigurationUsg_JavaClass/P2_MultipleNameAttributeInXmlBasedApplicationContextConfigurationResources.xml");
		P2_UsgMultipleNameAttributeInXmlBasedConfigurationAndApplicationContext emp1 = (P2_UsgMultipleNameAttributeInXmlBasedConfigurationAndApplicationContext) container
				.getBean("studObj2");
		emp1.display();

		System.out.println();
		P2_UsgMultipleNameAttributeInXmlBasedConfigurationAndApplicationContext emp2 = (P2_UsgMultipleNameAttributeInXmlBasedConfigurationAndApplicationContext) container
				.getBean("studObj4");
		emp2.display();

	}

}
