package Lec6_DifferentWayToConfigurePropertyUsgPropertyTagOfXml_ConstructorArgsTagOfXml_JavaConfiguratn_JavaAnnotaion_And_propertiesFile;

/*
 * PS:
 * Program to demonstrate the configuration of primitive and
 * non-primitive properties using XML <constructor-arg> tag
 * with type attribute.
 *
 *==================================================================
 *
 * 1. XML file mein constructor ke through primitive properties
 *    ki values directly value attribute ya <value> tag ka use
 *    karke configure (set) kar sakte hain.
 *
 * 2. Non-primitive properties ko configure karne ke liye
 *    unke data type ke according appropriate XML tags ka use
 *    karna padta hai.
 *
 *    <list>, <set>, <map> ya <ref> jaise tags ka use
 *    <constructor-arg> tag ke andar kar sakte hain.
 *
 * 3. Constructor ke har parameter ke liye separate
 *    <constructor-arg> tag use karna padta hai.
 *
 * 4. By default, Spring XML mein diye gaye constructor arguments
 *    ko unki sequence aur available type information ke basis
 *    par constructor parameters ke saath match karta hai.
 *
 *    Isliye XML arguments ka sequence constructor parameters
 *    ke sequence ke according rakhna chahiye.
 *
 * 5. Agar constructor parameters ko XML mein different sequence
 *    mein configure karna hai, toh index attribute ka use kar
 *    sakte hain.
 *
 *    Example:
 *    <constructor-arg index="1" value="44"/>
 *    <constructor-arg index="0" value="Vishal"/>
 *
 *    index -> Constructor parameter ki position identify karta hai.
 *
 * 6. type attribute ka use constructor argument ka data type
 *    specify karne ke liye kiya jata hai.
 *
 *    Example:
 *    <constructor-arg type="int" value="44"/>
 *    <constructor-arg type="java.lang.String" value="Vishal"/>
 *
 *    type -> Constructor argument ka data type specify karta hai.
 *
 *    NOTE:
 *    type attribute constructor arguments ka sequence change
 *    nahi karta. Ye mainly overloaded constructors ke case mein
 *    correct constructor ya argument type resolve karne mein
 *    Spring ki help karta hai.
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
                "/Lec6_DifferentWayToConfigurePropertyUsgPropertyTagOfXml_ConstructorArgsTagOfXml_JavaConfiguratn_JavaAnnotaion_And_propertiesFile/P6_PrimitiveNonPrimitivePropertyConfignUsgConstructorArgTagAndTypeAttribute.xml");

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

        stud.display();
    }
}
