package Lec6_DifferentWayToConfigurePropertyUsgPropertyTagOfXml_ConstructorArgsTagOfXml_JavaConfiguratn_JavaAnnotaion_And_propertiesFile;
/*
 * PS:
 * Program to demonstrate the configuration of primitive and
 * non-primitive (List, Map, etc.) properties using
 * Java-Based Configuration (@Configuration and @Bean).
 *
 * 1. In Java-Based Configuration, we can configure bean properties
 *    by creating and initializing objects inside a @Bean method.
 *
 * 2. We can initialize primitive and non-primitive properties
 *    in two ways:
 *
 *    a) Constructor-Based Initialization:
 *       We can pass primitive and non-primitive values directly
 *       through the parameterized constructor while creating
 *       the bean object.
 *
 *    b) Setter-Based Initialization:
 *       We can create the bean object using a no-argument
 *       constructor and initialize its properties by calling
 *       setter methods.
 *
 * 3. Primitive properties like String and int are initialized
 *    by directly passing their values.
 *
 * 4. Non-primitive properties like List and Map are initialized
 *    by creating their respective objects (ArrayList and HashMap)
 *    and passing them to the constructor or setter methods.
 *
 * 5. The @Bean annotation is used to register the returned
 *    object as a Spring Bean in the Spring IoC Container.
 *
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
