package Lec9_Autowiring_Usg_XmlBasedConfigurtn_JavaClassFile_JavaAnnotation;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class P1_XmlBasedAutoWiringMainApp {

	public static void main(String args[]) {

		ApplicationContext container = new ClassPathXmlApplicationContext(
				"Lec9_Autowiring_Usg_XmlBasedConfigurtn_JavaClassFile_JavaAnnotation/P1_XmlBasedAutoWiringConfigurationFile.xml");

		P1_StudentBeanClassForXmlBasedAutoWiring studObj1 = container.getBean("studObj",
				P1_StudentBeanClassForXmlBasedAutoWiring.class);
		studObj1.display();

		
		System.out.println("======================================");
		P1_AddressBeanClassForXmlBasedAutoWiring addressObj1 = container.getBean("addressObj",
				P1_AddressBeanClassForXmlBasedAutoWiring.class);
		addressObj1.display();

	}

}
