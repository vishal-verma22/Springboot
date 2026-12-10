package Lec6_DifferentWayToConfigurePropertyUsgPropertyTagOfXml_ConstructorArgsTagOfXml_JavaConfiguratn_JavaAnnotaion_And_propertiesFile;

/*
 * PS:
 * Program to demonstrate the configuration of non-primitive (List, ArrayList,
 * Set, Map, custom objects, etc.) properties using XML <property> tag.
 *
 * 2. XML file mein primitive properties ki values ko directly
 *    value attribute ka use karke configure (set) kar sakte hain.
 *
 * 3. Lekin non-primitive properties ko directly value attribute se
 *    configure nahi kar sakte. Non-primitive property ke data type
 *    ke according hume appropriate XML tag ka use karna padta hai.
 *
 *    <list>, <set>, <map> ya <ref> jaise tags ka use <property>
 *    tag ke andar karke required values configure (set) kar sakte hain.
 *
 *    Example:
 *
 *    List Property:
 *    <property name="subject">
 *        <list>   -->xml  list tag
 *            <value>Java</value>
 *            <value>Python</value>
 *        </list>
 *    </property>
 *
 *    Map Property:
 *    <property name="studentDetails">
 *        <map>  ->xml  map tag
 *            <entry key="name" value="Vishal"/>
 *            <entry key="rollno" value="66"/>
 *        </map>
 *    </property>
 */


import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class P3_PrimitiveNonPrimitivePropertyConfiguratnUsgXmlPropertyTagAndPropertiesFileMainApp {
	
	
	public static void main(String args[]) {

		ApplicationContext container = new ClassPathXmlApplicationContext(
				"/Lec6_DifferentWayToConfigurePropertyUsgPropertyTagOfXml_ConstructorArgsTagOfXml_JavaConfiguratn_JavaAnnotaion_And_propertiesFile/P2_NonPrimitivePropertyConfignUsgPropertyTagOfXml.xml");
		P2_NonPrimitivePropertyConfignStudenBeanUsgPropertyTagOfXml stud = container.getBean("studObj",
				P2_NonPrimitivePropertyConfignStudenBeanUsgPropertyTagOfXml.class);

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
