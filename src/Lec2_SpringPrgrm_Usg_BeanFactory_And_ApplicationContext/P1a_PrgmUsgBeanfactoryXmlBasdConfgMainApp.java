/*
 * Is program mein hum Spring Framework ke BeanFactory IoC Container
 * aur XML-based configuration ka use kar rahe hain.
 *
 * XML file mein different bean IDs define karke Student class ke
 * multiple objects create aur access karna demonstrate kar rahe hain.
 */

package Lec2_SpringPrgrm_Usg_BeanFactory_And_ApplicationContext;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.xml.XmlBeanFactory;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;

public class P1a_PrgmUsgBeanfactoryXmlBasdConfgMainApp {

	public static void main(String[] args) {

		Resource resource = new ClassPathResource(
				"Lec2_SpringPrgrm_Usg_BeanFactory_And_ApplicationContext/P1a_XmlBasedBeanConfigurationResources.xml");
		BeanFactory container = new XmlBeanFactory(resource);
		P1a_PrgmUsgBeanfactoryXmlBasedConfigurationAcessingMethod stud = (P1a_PrgmUsgBeanfactoryXmlBasedConfigurationAcessingMethod) container
				.getBean("studObj1");

		stud.display();
		stud.setBranch("DS"); // changing branch comp to it

		System.out.println(stud.getBranch());

		System.out.println("\n============");

		P1a_PrgmUsgBeanfactoryXmlBasedConfigurationAcessingMethod stud1 = (P1a_PrgmUsgBeanfactoryXmlBasedConfigurationAcessingMethod) container
				.getBean("studObj2");

		stud1.display();

	}

}
