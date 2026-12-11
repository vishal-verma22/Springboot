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
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
public class P7_PrimitiveNonPrimitivePropertyConfiguratnUsgJavaConfguratnMainApp {
	
	
	public static void main(String args[]) {

		ApplicationContext container = new AnnotationConfigApplicationContext(P7_JavaConfiguratnFileForPrimitiveNonPrimitivePropertyConfigurtn.class);
				
		P7_PrimitiveNonPrimitivePropertyConfignStudenBeanUsgJavaConfiguratnFile stud = container
				.getBean("studObj",
				P7_PrimitiveNonPrimitivePropertyConfignStudenBeanUsgJavaConfiguratnFile.class);

	
		stud.display();
	}

}
