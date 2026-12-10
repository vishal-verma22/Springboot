package Lec6_DifferentWayToConfigurePropertyUsgPropertyTagOfXml_ConstructorArgsTagOfXml_JavaConfiguratn_JavaAnnotaion_And_propertiesFile;

/*
 * PS:
 * Program to demonstrate the configuration of primitive (int, float, double, char, etc.)
 * properties using XML <property> tag.
 */
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class P1_PrimitivePropertyConfiguratnUsgXmlPropertyTagMainApp {
	public static void main(String args[]) {

		ApplicationContext container = new ClassPathXmlApplicationContext(
				"Lec6_DifferentWayToConfigureNonPrimitivePropertyUsgPropertyTag_JavaConfiguratn_Constructor_usg_propertiesFile/P1_PrimitivePropertyConfignUsgPropertyTagOfXml.xml");

		P1_PrimitivePropertyConfignStudenBeanUsgPropertyTagOfXml stud = container.getBean("studObj",
				P1_PrimitivePropertyConfignStudenBeanUsgPropertyTagOfXml.class);

		// .class ka use karne se getBean() method automatically
		// required class type ka object return karta hai,
		// isliye separately typecasting karne ki jarurat nahi padti.
		// Without .class (Explicit Typecasting)
		// Student stud = (Student) container.getBean("studObj");
		// With .class (Automatic Typecasting)
		// Student stud = container.getBean("studObj", Student.class);
		
		stud.display();
	}

}
