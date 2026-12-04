
package Lec3_Id_And_Name_Component_And_ConfigurationUsg_JavaClass;

import org.springframework.context.ApplicationContext;

// Demonstrating Same Value for ID and Name Attributes
// Given to a Single Bean in XML-Based Configuration
// we can also give same id value and same name value  in an bean object
/*
 * PS:
 *
 * Create a Spring application using XML-based configuration and
 * ApplicationContext to demonstrate that the same value can be
 * assigned to both the id and name attributes of a single bean
 * definition in an XML resource file.
 *
 * For example:
 *
 * id="studObj1"
 * name="studObj1"
 *
 * Both attributes contain the same value for a single bean.
 *
 */

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class P5_DemonstratingSameValueForIdAndNameAttributesGivenToABeanMainApp {

	public static void main(String args[]) {

		ApplicationContext container = new ClassPathXmlApplicationContext(
				"/Lec3_Id_And_Name_Component_And_ConfigurationUsg_JavaClass/P5_SameValueForIdAndNameAttributesGivenToABeanInXmlBasedApplicationContextConfigurationResources.xml");
		P5_SameValueForIdAndNameAttributesInXmlBasedConfigurationAndApplicationContext emp1 = (P5_SameValueForIdAndNameAttributesInXmlBasedConfigurationAndApplicationContext) container
				.getBean("studObj1");

		emp1.display();

	}

}
