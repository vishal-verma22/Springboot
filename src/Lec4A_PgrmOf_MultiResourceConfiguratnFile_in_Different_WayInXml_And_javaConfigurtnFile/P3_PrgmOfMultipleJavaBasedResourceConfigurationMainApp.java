package Lec4A_PgrmOf_MultiResourceConfiguratnFile_in_Different_WayInXml_And_javaConfigurtnFile;
//Note: We used the same Student and Teacher JavaBean classes which were created in P1.

/*
 * Problem Statement:
 *
 * In this program, we create separate Java-based configuration
 * classes for Student and Teacher.
 *
 * We create multiple Student and Teacher objects using
 * @Bean annotation and configure them in their respective
 * configuration classes.
 *
 * Then, we load both configuration classes into a single
 * ApplicationContext container using AnnotationConfigApplicationContext.
 *
 * Finally, we retrieve all the beans using their bean names
 * and display their details.
 */

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class P3_PrgmOfMultipleJavaBasedResourceConfigurationMainApp {

	public static void main(String[] args) {
		

		ApplicationContext container=new AnnotationConfigApplicationContext(P3_StudentJavaBasedConfiguration.class,P3_TeacherJavaBasedConfiguration.class);
		P1_StudntPrgmOfMultipleXmlResourceConfigurationAndApplicationContext stud1=(P1_StudntPrgmOfMultipleXmlResourceConfigurationAndApplicationContext)container.getBean("createStudObj1");
		stud1.display();
		System.out.println("-----------------------------");
		
		P1_StudntPrgmOfMultipleXmlResourceConfigurationAndApplicationContext stud2=(P1_StudntPrgmOfMultipleXmlResourceConfigurationAndApplicationContext)container.getBean("createStudObj2");
		stud2.display();
		
		
		
		System.out.println("===========================================");

		P1_TeacherPrgmOfMultipleXmlResourceConfigurationAndApplicationContext tech1=(P1_TeacherPrgmOfMultipleXmlResourceConfigurationAndApplicationContext)container.getBean("createTeacherObj1");
		tech1.display();
		System.out.println("-----------------------------");
		
		P1_TeacherPrgmOfMultipleXmlResourceConfigurationAndApplicationContext tech2=(P1_TeacherPrgmOfMultipleXmlResourceConfigurationAndApplicationContext)container.getBean("createTeacherObj2");
		tech2.display();
		
	}

}
