package Lec6_DifferentWayToConfigurePropertyUsgPropertyTagOfXml_ConstructorArgsTagOfXml_JavaConfiguratn_JavaAnnotaion_And_propertiesFile;
/*
 * PS:
 * Program to demonstrate the configuration of primitive and
 * non-primitive properties using XML <constructor-arg> tag.
 * 
 *==================================================================
 *
 * 2. XML file mein constructor ke through primitive properties
 *    ki values directly value attribute ya <value> tag ka use
 *    karke configure (set) kar sakte hain.
 *
 * 3. Lekin non-primitive properties ko configure karne ke liye
 *    unke data type ke according appropriate XML tag ka use
 *    karna padta hai.
 *
 *    <list>, <set>, <map> ya <ref> jaise tags ka use
 *    <constructor-arg> tag ke andar kar sakte hain.
 *
 * 4. Constructor ke har parameter ke liye separate
 *    <constructor-arg> tag use karna padta hai.
 *
 *    Example:
 *
 *    Primitive Property:
 *    <constructor-arg value="Vishal"/>
 *
 *    List Property:
 *    <constructor-arg>
 *        <list>
 *            <value>22</value>
 *            <value>11</value>
 *        </list>
 *    </constructor-arg>
 *
 *    Map Property:
 *    <constructor-arg>
 *        <map>
 *            <entry key="Java" value="98"/>
 *            <entry key="Python" value="99"/>
 *        </map>
 *    </constructor-arg>
 *    
 *    NOTE:
 *
 * 5. XML file mein <constructor-arg> tags ke andar values
 *    jis sequence mein provide ki jaati hain, Spring default
 *    case mein constructor ke parameters ko usi sequence ke
 *    according assign karta hai.
 *
 *    Isliye XML mein values ka sequence aur Bean class ke
 *    constructor parameters ka sequence same hona chahiye.
 *
 *    Agar dono ka sequence different hoga, toh values galat
 *    parameters ko assign ho sakti hain ya type mismatch ki
 *    wajah se error aa sakta hai.
 *
 * 6. Agar hume constructor parameters ko XML mein different
 *    sequence mein configure karna hai, toh hum 2 attributes
 *    ka use kar sakte hain:
 *
 *    1. index attribute:
 *       index attribute ka use karke specify kar sakte hain
 *       ki XML ki value constructor ke kis parameter ke liye hai.
 *
 *       Example:
 *       <constructor-arg index="1" value="44"/>
 *       <constructor-arg index="0" value="Vishal"/>
 *
 *    2. type attribute:
 *       type attribute ka use karke constructor parameter ka
 *       data type specify kar sakte hain, jisse Spring correct
 *       constructor argument identify kar sake.
 *
 *       Example:
 *       <constructor-arg type="int" value="44"/>
 *       <constructor-arg type="java.lang.String" value="Vishal"/>
 *
 *   
 *    index -> Constructor parameter ki position identify karta hai.
 *    type  -> Constructor parameter ka data type identify karta hai.
 *
 *    Agar same data type ke multiple constructor parameters hain,
 *    toh unhe uniquely identify karne ke liye index attribute
 *    use karna better hai.
 */
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class P6_PrimitiveNonPrimitivePropertyConfiguratnUsgXmlConstructorArgTagAndTypeAttributeMainApp {

	public static void main(String args[]) {

		ApplicationContext container = new ClassPathXmlApplicationContext(
				"/Lec6_DifferentWayToConfigurePropertyUsgPropertyTagOfXml_ConstructorArgsTagOfXml_JavaConfiguratn_JavaAnnotaion_And_propertiesFile/P4_PrimitiveNonPrimitivePropertyConfignUsgConstructorArgsTagOfXml.xml");
		P4_PrimitiveNonPrimitivePropertyConfignStudenBeanUsgConstructorArgsOfXml stud = container.getBean("studObj",
				P4_PrimitiveNonPrimitivePropertyConfignStudenBeanUsgConstructorArgsOfXml.class);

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
