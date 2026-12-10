package Lec6_DifferentWayToConfigurePropertyUsgPropertyTagOfXml_ConstructorArgsTagOfXml_JavaConfiguratn_JavaAnnotaion_And_propertiesFile;

// Note in this we using the P4 bean class i.e 
//P4_PrimitiveNonPrimitivePropertyConfignStudenBeanUsgConstructorArgsOfXml.java

/*
 * PS:
 * Program to demonstrate the configuration of primitive and
 * non-primitive properties using XML <constructor-arg> tag
 * and configuring constructor arguments using index attribute.
 *
 *==================================================================
 * NOTE:
 *
 * 1. By default, Spring constructor arguments ko unki position
 *    (sequence) ke according match karta hai.
 *
 *    Lekin agar hum kisi <constructor-arg> mein index ya type
 *    attribute provide karte hain, toh Spring us argument ko
 *    diye gaye index ya type ke according identify karta hai
 *    aur remaining arguments ko unki available data type
 *    information ke basis par automatically match karne ki
 *    koshish karta hai.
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
 * 5. XML file mein <constructor-arg> tags ke andar values
 *    jis sequence mein provide ki jaati hain, Spring default
 *    case mein constructor ke parameters ko usi sequence ke
 *    according assign karta hai.
 *
 *    Isliye XML mein values ka sequence aur Bean class ke
 *    constructor parameters ka sequence same hona chahiye.
 *
 *    Agar dono ka sequence different hoga, toh type mismatch
 *    ki wajah se error aa sakta hai.
 *
 * 6. Agar hume constructor arguments ko XML mein different
 *    sequence mein configure karna hai, toh hum index aur
 *    type attributes ka use kar sakte hain.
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
 *       type attribute ka use karke constructor argument ka
 *       data type specify kar sakte hain, jisse Spring correct
 *       constructor parameter identify kar sake.
 *
 *       Example:
 *       <constructor-arg type="int" value="44"/>
 *       <constructor-arg type="java.lang.String" value="Vishal"/>
 *
 *    NOTE:
 *    index -> Constructor parameter ki position identify karta hai.
 *    type  -> Constructor parameter ka data type identify karta hai.
 *
 *    Agar same data type ke multiple constructor parameters hain,
 *    toh unhe identify karne ke liye index attribute use karna
 *    better hai.
 *
 *==================================================================
 */

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class P5_PrimitiveNonPrimitivePropertyConfiguratnUsgXmlConstructorArgTagAndIndexAttributeMainApp {

    public static void main(String args[]) {

        //====================================================
        // Creating Spring Container
        //====================================================

        ApplicationContext container = new ClassPathXmlApplicationContext(
                "/Lec6_DifferentWayToConfigurePropertyUsgPropertyTagOfXml_ConstructorArgsTagOfXml_JavaConfiguratn_JavaAnnotaion_And_propertiesFile/P5_PrimitiveNonPrimitivePropertyConfignUsgConstructorArgsTagAndIndexAttribute.xml");

        //====================================================
        // Retrieving Bean from Spring Container
        //====================================================

        P4_PrimitiveNonPrimitivePropertyConfignStudenBeanUsgConstructorArgsOfXml stud =
                container.getBean("studObj",
                        P4_PrimitiveNonPrimitivePropertyConfignStudenBeanUsgConstructorArgsOfXml.class);

        // .class ka use karne se getBean() method automatically
        // required class type ka object return karta hai,
        // isliye separately typecasting karne ki jarurat nahi padti.

        // Without .class (Explicit Typecasting)
        // Student stud = (Student) container.getBean("studObj");

        // With .class (Automatic Typecasting)
        // Student stud = container.getBean("studObj", Student.class);

        //====================================================
        // Displaying Student Details
        //====================================================

        stud.display();
    }
}
