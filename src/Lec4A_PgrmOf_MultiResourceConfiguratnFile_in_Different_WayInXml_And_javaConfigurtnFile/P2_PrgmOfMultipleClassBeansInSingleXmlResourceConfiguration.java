package Lec4A_PgrmOf_MultiResourceConfiguratnFile_in_Different_WayInXml_And_javaConfigurtnFile;

//Note: We used the same Student and Teacher JavaBean classes which were created in P1.

/* Problem Statement:
 *
 * In this program, we create a single XML configuration
 * file for both Student and Teacher classes.
 *
 * We configure multiple Student and Teacher beans in the
 * same XML file and load it into a single ApplicationContext
 * container.
 *
 * Then, we retrieve all Student and Teacher objects using
 * their respective bean IDs and display their details.
 */

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class P2_PrgmOfMultipleClassBeansInSingleXmlResourceConfiguration {
	

	public static void main(String args[]) {

		// ================================================
		// Main Logic:
		// ================================================

		// Yaha humne Student aur Teacher ke liye alag-alag
		// XML configuration files create ki hain.
		//
		// Student XML file mein Student class ke beans
		// configure kiye hain.
		//
		// Teacher XML file mein Teacher class ke beans
		// configure kiye hain.
		//
		// Kyunki ClassPathXmlApplicationContext constructor
		// variable arguments (varargs) accept karta hai,
		// isliye hum ek saath multiple XML file paths pass kar sakte hain.
		// Isse ek hi container dono XML files ke andar
		// configured beans ko manage kar sakta hai.

		ApplicationContext container = new ClassPathXmlApplicationContext(

				"Lec4_PgrmOf_Component_beanScope_multiResourceConfiguratn/P1_StudentXmlResourceConfiguration.xml",

				"Lec4_PgrmOf_Component_beanScope_multiResourceConfiguratn/P1_TeacherXmlResourceConfiguration.xml");

		// ================================================
		// Retrieving Student Objects
		// ================================================

		// Student 1 object
		// Bean ID ke through Student ka object retrieve kiya.

		P1_StudntPrgmOfMultipleXmlResourceConfigurationAndApplicationContext std1 =
				(P1_StudntPrgmOfMultipleXmlResourceConfigurationAndApplicationContext)
				container.getBean("studObj1");

		std1.display();

		System.out.println("-----------------------------------------");

		// Student 2 object
		// Same Student class ka second bean retrieve kiya.

		P1_StudntPrgmOfMultipleXmlResourceConfigurationAndApplicationContext std2 =
				(P1_StudntPrgmOfMultipleXmlResourceConfigurationAndApplicationContext)
				container.getBean("studObj2");

		std2.display();

		System.out.println("===============================");

		// ================================================
		// Retrieving Teacher Objects
		// ================================================

		// Teacher 1 object
		// Teacher XML file se first Teacher bean retrieve kiya.

		P1_TeacherPrgmOfMultipleXmlResourceConfigurationAndApplicationContext tech1 =
				(P1_TeacherPrgmOfMultipleXmlResourceConfigurationAndApplicationContext)
				container.getBean("teacherObj1");

		tech1.display();

		System.out.println("-----------------------------------------");

		// Teacher 2 object
		// Same Teacher class ka second bean retrieve kiya.

		P1_TeacherPrgmOfMultipleXmlResourceConfigurationAndApplicationContext tech2 =
				(P1_TeacherPrgmOfMultipleXmlResourceConfigurationAndApplicationContext)
				container.getBean("teacherObj2");

		tech2.display();
	}


}
