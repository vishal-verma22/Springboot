
package Lec6_DifferentWayToConfigurePropertyUsgPropertyTagOfXml_ConstructorArgsTagOfXml_JavaConfiguratn_JavaAnnotaion_And_propertiesFile;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/*
 * PS:
 *
 * Program to demonstrate the configuration of primitive and
 * non-primitive properties using Java Annotations and an
 * external Properties File.
 *
 * 1. Uses @Component annotation to register the Student class
 *    as a Spring Bean.
 *
 * 2. Uses @PropertySource annotation to load property values
 *    from an external Properties File.
 *
 * 3. Uses @Value annotation with ${key} placeholders to inject
 *    primitive and non-primitive property values.
 *
 * 4. Demonstrates the initialization of String and int properties.
 *
 * 5. Demonstrates the initialization of List<Integer> and
 *    Map<String, Integer> properties.
 *
 * 6. Uses AnnotationConfigApplicationContext to initialize
 *    the Spring IoC Container and retrieve the Student Bean.
 *
 * 7. Calls the display() method to display Student details.
 */

public class P10_PrimitiveNonPrimitivePropertyConfiguratnUsgJavaAnnotationAndPropertiesFileMainApp {

    public static void main(String args[]) {

        // Creating Spring IoC Container using Component Class

        AnnotationConfigApplicationContext container =
                new AnnotationConfigApplicationContext(
                		P10_PrimitiveNonPrimitivePropertyConfignStudenBeanUsgJavaAnnotaionAndPropertiesFile.class);

        // Retrieving Student Bean from Spring IoC Container

        P10_PrimitiveNonPrimitivePropertyConfignStudenBeanUsgJavaAnnotaionAndPropertiesFile stud =
                container.getBean("studObj",
                		P10_PrimitiveNonPrimitivePropertyConfignStudenBeanUsgJavaAnnotaionAndPropertiesFile.class);

        stud.display();

        container.close();

    }

}
