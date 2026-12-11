package Lec6_DifferentWayToConfigurePropertyUsgPropertyTagOfXml_ConstructorArgsTagOfXml_JavaConfiguratn_JavaAnnotaion_And_propertiesFile;

/*
 * 
 * Java-Based Configuration class to configure primitive and
 * non-primitive properties of the Student Bean.
 *
 * 1. Uses @Configuration annotation to declare this class
 *    as a Spring Configuration class.
 *
 * 2. Uses @Bean annotation to register the Student object
 *    in the Spring IoC Container.
 *
 * 3. Demonstrates two ways of initializing bean properties:
 *
 *    a) Constructor-Based Initialization:
 *       Initializes all primitive and non-primitive properties
 *       by passing values through the parameterized constructor.
 *
 *    b) Setter-Based Initialization:
 *       Creates the Student object using a no-argument constructor
 *       and initializes properties using setter methods.
 *
 * 4. Currently, Constructor-Based Initialization is executed.
 *    Setter-Based Initialization is kept in comments.
 */
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class P7_JavaConfiguratnFileForPrimitiveNonPrimitivePropertyConfigurtn {

	@Bean(name = "studObj")
	public P7_PrimitiveNonPrimitivePropertyConfignStudenBeanUsgJavaConfiguratnFile createStudntObj() {

		List<Integer> mbNo = new ArrayList<>();
		mbNo.add(3256243);
		mbNo.add(017000);
		mbNo.add(91235648);
		mbNo.add(8868858);
		mbNo.add(36975200);

		Map<String, Integer> subjAndMark = new HashMap<>();
		subjAndMark.put("NLP", 96);
		subjAndMark.put("ML", 98);
		subjAndMark.put("DS", 80);
		subjAndMark.put("DBMS", 69);

		// if we want to initlize the property value from constructor
		P7_PrimitiveNonPrimitivePropertyConfignStudenBeanUsgJavaConfiguratnFile stud1 = new P7_PrimitiveNonPrimitivePropertyConfignStudenBeanUsgJavaConfiguratnFile(
				"rahul", 36, mbNo, subjAndMark);

		// if we want to initlize the property value from setter method

		/*
		 * 
		 * P7_PrimitiveNonPrimitivePropertyConfignStudenBeanUsgJavaConfiguratnFile stud1
		 * = new
		 * P7_PrimitiveNonPrimitivePropertyConfignStudenBeanUsgJavaConfiguratnFile();
		 * 
		 * stud1.setName("sanika jadhav"); stud1.setMobileNo(mbNo); stud1.setRollno(69);
		 * 
		 * stud1.setSubjectAndMark(subjAndMark);
		 * 
		 */

		return stud1;
	}

}
