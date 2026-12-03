package Lec2_SpringPrgrm_Usg_BeanFactory_And_ApplicationContext;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;


public class P2_StudentSpringPrgmMainApp {

	public static void main(String args[]) {

		ApplicationContext container = new ClassPathXmlApplicationContext(
				"Lec2_SpringPrgrm_Usg_BeanFactory_And_ApplicationContext/P2_XmlBasedApplicationContextConfigurationResources.xml");

		P2_StudentSpringPrgmUsgApplicationContextXmlBasedConfiguration stud1 = (P2_StudentSpringPrgmUsgApplicationContextXmlBasedConfiguration) container
				.getBean("studBean1");

		stud1.display();

	}

}
