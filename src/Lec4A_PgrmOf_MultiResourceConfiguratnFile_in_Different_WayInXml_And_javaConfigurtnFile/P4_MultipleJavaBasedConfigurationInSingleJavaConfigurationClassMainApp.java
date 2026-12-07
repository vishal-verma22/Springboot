package Lec4A_PgrmOf_MultiResourceConfiguratnFile_in_Different_WayInXml_And_javaConfigurtnFile;

//Note: We used the same Student and Teacher JavaBean classes which were created in P1.

/*
 * Problem Statement:
 *
 * In this program, we create a single Java-based configuration
 * class for both Student and Teacher.
 *
 * We configure multiple Student and Teacher beans in the
 * same configuration class using @Bean annotation.
 *
 * Then, we load this single configuration class into
 * ApplicationContext using AnnotationConfigApplicationContext.
 *
 * Finally, we retrieve all the beans using their bean names
 * and display their details.
 */
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class P4_MultipleJavaBasedConfigurationInSingleJavaConfigurationClassMainApp {

	
	public static void main(String[] args) {
		// ================================================
		// Main Logic:
		// ================================================

		// Yaha humne Student aur Teacher dono classes ke
		// multiple objects ko ek hi Java-based configuration
		// class mein configure kiya hai.
		//
		// @Configuration annotation se class ko configuration
		// class declare kiya hai aur @Bean annotation ka use
		// karke multiple beans create kiye hain.
		//
		// Ab hum us single configuration class ko
		// AnnotationConfigApplicationContext ke through
		// ApplicationContext container mein load karenge.
		//
		// Isse ek hi container Student aur Teacher dono
		// classes ke beans ko manage kar sakta hai.

		ApplicationContext container = new AnnotationConfigApplicationContext(
				P4_MultipleClassJavaBasedConfiguration.class);
		P1_StudntPrgmOfMultipleXmlResourceConfigurationAndApplicationContext stud1 = (P1_StudntPrgmOfMultipleXmlResourceConfigurationAndApplicationContext) container
				.getBean("createStudObj1");
		stud1.display();
		System.out.println("-----------------------------");

		P1_StudntPrgmOfMultipleXmlResourceConfigurationAndApplicationContext stud2 = (P1_StudntPrgmOfMultipleXmlResourceConfigurationAndApplicationContext) container
				.getBean("createStudObj2");
		stud2.display();

		System.out.println("===========================================");

		P1_TeacherPrgmOfMultipleXmlResourceConfigurationAndApplicationContext tech1 = (P1_TeacherPrgmOfMultipleXmlResourceConfigurationAndApplicationContext) container
				.getBean("createTeacherObj1");
		tech1.display();
		System.out.println("-----------------------------");

		P1_TeacherPrgmOfMultipleXmlResourceConfigurationAndApplicationContext tech2 = (P1_TeacherPrgmOfMultipleXmlResourceConfigurationAndApplicationContext) container
				.getBean("createTeacherObj2");
		tech2.display();

	}

}
