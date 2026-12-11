
package Lec6_DifferentWayToConfigurePropertyUsgPropertyTagOfXml_ConstructorArgsTagOfXml_JavaConfiguratn_JavaAnnotaion_And_propertiesFile;

/*
 * PS:
 * Program to demonstrate the configuration of primitive and
 * non-primitive properties of multiple Student Beans using
 * Java-Based Configuration and an external Properties File.
 *
 * 1. Uses @PropertySource annotation to load an external
 *    .properties file into the Spring Environment.
 *
 * 2. Uses @Value annotation to inject primitive and
 *    non-primitive property values from the Properties File
 *    into the instance variables of the Configuration class.
 *
 * 3. Uses separate property keys and instance variables to
 *    configure multiple Student objects.
 *
 * 4. Uses @Configuration annotation to declare the Java
 *    Configuration class.
 *
 * 5. Uses @Bean annotation to create and register multiple
 *    Student objects in the Spring IoC Container.
 *
 * 6. Demonstrates two ways to initialize Student Bean properties:
 *
 *    a) Setter-Based Initialization:
 *       Creates the Student object using a no-argument
 *       constructor and initializes its properties using
 *       setter methods.
 *
 *    b) Constructor-Based Initialization:
 *       Creates the Student object and initializes all its
 *       properties by passing values through a parameterized
 *       constructor.
 *
 * 7. Uses AnnotationConfigApplicationContext to initialize
 *    the Spring IoC Container and retrieve multiple Student
 *    Beans using their respective Bean names.
 *
 * NOTE:
 * The Properties File name and Java Configuration class name
 * do not need to be the same.
 *
 * The Properties File is connected to the Configuration class
 * through the file path specified in @PropertySource.
 *
 *sdtProperties File mein define ki hui property keys,
 * @Value annotation ke andar diye gaye placeholders se
 * match honi chahiye.
 *
 * Example:
 * Properties File     : student1.name=Ansh Lot
 * @Value Placeholder  : @Value("${student1.name}")
 */


import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class P8_PrimitiveNonPrimitivePropertyConfiguratnUsgJavaConfguratnAndPropertisFileMainApp {

    public static void main(String args[]) {

        // Creating Spring IoC Container using Java-Based Configuration

        ApplicationContext container = new AnnotationConfigApplicationContext(
                P8_JavaConfiguratnFileForPrimitiveNonPrimitivePropertyConfigurtnUsgPropertiesFile.class);


        // Retrieving Student 1 Bean from Spring IoC Container

        P8_PrimitiveNonPrimitivePropertyConfignStudenBeanUsgJavaConfiguratnFileAndPropertiesFile stud1 =
                container.getBean("studObj1",
                        P8_PrimitiveNonPrimitivePropertyConfignStudenBeanUsgJavaConfiguratnFileAndPropertiesFile.class);

        stud1.display();


        System.out.println("===================================");


        // Retrieving Student 2 Bean from Spring IoC Container

        P8_PrimitiveNonPrimitivePropertyConfignStudenBeanUsgJavaConfiguratnFileAndPropertiesFile stud2 =
                container.getBean("studObj2",
                        P8_PrimitiveNonPrimitivePropertyConfignStudenBeanUsgJavaConfiguratnFileAndPropertiesFile.class);

        stud2.display();

    }

}
