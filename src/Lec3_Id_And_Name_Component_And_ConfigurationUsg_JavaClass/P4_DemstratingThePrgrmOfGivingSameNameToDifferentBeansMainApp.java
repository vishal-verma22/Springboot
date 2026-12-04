package Lec3_Id_And_Name_Component_And_ConfigurationUsg_JavaClass;


// Demonstrating Separation of Multiple Name Attribute Values
// in XML Resource File

/*
 * PS:
 *
 * Create a Spring application using XML-based configuration and
 * ApplicationContext to understand how multiple names provided
 * in the name attribute of the bean tag can be separated.
 *
 * We can separate multiple bean names using different separators such as
 * 1. Space ( )
 * 2. Comma (,)
 * 3. Semicolon (;)
 * 4. Mixed Separators (Space, Comma and Semicolon together)
 *
 * For example:
 * name="studObj1 studObj2 studObj3"   			-->separated using space
 * name="studObj1,studObj2,studObj3"   			-->separated using comma(,)
 * name="studObj1;studObj2;studObj3"    			-->separated using semicolon(;)
 * name="studObj1;studObj2 studObj3,studObj4"  	--> Separated using mixed separators
 *
 *
 */

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class P4_DemstratingThePrgrmOfGivingSameNameToDifferentBeansMainApp {

	public static void main(String args[]) {

		ApplicationContext container = new ClassPathXmlApplicationContext(
				"Lec3_Id_And_Name_Component_And_ConfigurationUsg_JavaClass/P2_MultipleNameAttributeInXmlBasedApplicationContextConfigurationResources.xml");
		P2_UsgMultipleNameAttributeInXmlBasedConfigurationAndApplicationContext emp1 = (P2_UsgMultipleNameAttributeInXmlBasedConfigurationAndApplicationContext) container
				.getBean("studObj1P5_SameValueForIdAndNameAttributesInXmlBasedConfigurationAndApplicationContext"); 
		emp1.display();

		

	}

}
