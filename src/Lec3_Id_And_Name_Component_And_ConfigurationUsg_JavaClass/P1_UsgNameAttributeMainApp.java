package Lec3_Id_And_Name_Component_And_ConfigurationUsg_JavaClass;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class P1_UsgNameAttributeMainApp {

	public static void main(String[] args) {


		ApplicationContext container=new ClassPathXmlApplicationContext("Lec3_Id_And_Name_Component_And_ConfigurationUsg_JavaClass/P1_XmlBasedApplicationContextConfigurationResources.xml");
		P1_UsgNameAttributeWithXmlBasedConfigurationAndApplicationContext std1=(P1_UsgNameAttributeWithXmlBasedConfigurationAndApplicationContext)container.getBean("studObj1");
		
		std1.display();
	}

}
