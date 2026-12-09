package Lec5_BeanLifeCycle_DifferentWayToCreateTheObjectAndInitilizeInstanceVariable;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class P5_InitilizingTheBeanInstanceVariableUsgPropertyTagInXmlMainApp {

	public static void main(String[] args) {

		ApplicationContext container =new ClassPathXmlApplicationContext("Lec5_BeanLifeCycle_DifferentWayToCreateTheObjectAndInitilizeInstanceVariable/P5_StudentXmlBasedApplicatnConfigForInitilizingTheBeanInstanceVariableUsgPropertyTag.xml");
		
		P5_StudentBeanClass std=(P5_StudentBeanClass)container.getBean("studObj");
		std.display();
	}

}
