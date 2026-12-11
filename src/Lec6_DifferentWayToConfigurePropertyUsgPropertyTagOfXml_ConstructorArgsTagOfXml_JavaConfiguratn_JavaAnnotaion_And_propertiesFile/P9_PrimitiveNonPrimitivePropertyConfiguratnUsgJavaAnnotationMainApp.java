
package Lec6_DifferentWayToConfigurePropertyUsgPropertyTagOfXml_ConstructorArgsTagOfXml_JavaConfiguratn_JavaAnnotaion_And_propertiesFile;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/*
 * PS:
 * Program to demonstrate the configuration of primitive and
 * non-primitive properties using Java Annotations
 * (@Component and @Value).
 *
 * 1. Uses @Component annotation to create and register
 *    the Student class as a Spring Bean.
 *
 * 2. Uses @Value annotation on setter methods to inject
 *    primitive and non-primitive property values.
 *
 * 3. Demonstrates the initialization of primitive properties
 *    such as String and int.
 *
 * 4. Demonstrates the initialization of non-primitive properties
 *    such as List<Integer> and Map<String, Integer>.
 *
 * 5. Uses AnnotationConfigApplicationContext to initialize
 *    the Spring IoC Container and retrieve the Student Bean.
 *
 * 6. Calls the display() method to display the Student details.
 */

public class P9_PrimitiveNonPrimitivePropertyConfiguratnUsgJavaAnnotationMainApp {

    public static void main(String args[]) {

        // Creating Spring IoC Container using Component Class

        AnnotationConfigApplicationContext container =
                new AnnotationConfigApplicationContext(
                        P9_PrimitiveNonPrimitivePropertyConfignStudenBeanUsgJavaAnnotaion.class);

        // Retrieving Student Bean from Spring IoC Container

        P9_PrimitiveNonPrimitivePropertyConfignStudenBeanUsgJavaAnnotaion stud =
                container.getBean("studObj",
                        P9_PrimitiveNonPrimitivePropertyConfignStudenBeanUsgJavaAnnotaion.class);

        stud.display();

        container.close();

    }

}
