
package Lec6_DifferentWayToConfigurePropertyUsgPropertyTagOfXml_ConstructorArgsTagOfXml_JavaConfiguratn_JavaAnnotaion_And_propertiesFile;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

/*
 * PS:
 * Java-Based Configuration class to configure primitive and
 * non-primitive properties of multiple Student Beans using an
 * external Properties File.
 *
 * 1. Uses @Configuration annotation to declare this class
 *    as a Spring Configuration class.
 *
 * 2. Uses @PropertySource annotation to load an external
 *    .properties file into the Spring Environment.
 *
 * 3. Uses @Value annotation to inject property values from
 *    the Properties File into the instance variables of
 *    this Configuration class.
 *
 * 4. Uses separate property keys and instance variables to
 *    configure multiple Student objects.
 *
 * 5. Uses @Bean annotation to create and register multiple
 *    Student objects in the Spring IoC Container.
 *
 * 6. Initializes Student Bean properties using setter methods
 *    by passing the values injected from the Properties File.
 */

@Configuration
@PropertySource(value = {
        "classpath:Lec6_DifferentWayToConfigurePropertyUsgPropertyTagOfXml_ConstructorArgsTagOfXml_JavaConfiguratn_JavaAnnotaion_And_propertiesFile/P8_studentClassValueInitilizatn.properties"
})
public class P8_JavaConfiguratnFileForPrimitiveNonPrimitivePropertyConfigurtnUsgPropertiesFile {

    // Student 1 Properties

    @Value("${student1.name}")
    private String name1;

    @Value("${student1.rollno}")
    private int rollno1;

    @Value("#{'${student1.mobileNo}'.split(',')}")
    private List<Integer> mbNo1;

    @Value("#{${student1.subjectAndMark}}")
    private Map<String, Integer> subjAndMark1;


    // Student 2 Properties

    @Value("${student2.name}")
    private String name2;

    @Value("${student2.rollno}")
    private int rollno2;

    @Value("#{'${student2.mobileNo}'.split(',')}")
    private List<Integer> mbNo2;

    @Value("#{${student2.subjectAndMark}}")
    private Map<String, Integer> subjAndMark2;


    // Student 1 Bean Creation and Property Initialization

    @Bean(name = "studObj1")
    public P8_PrimitiveNonPrimitivePropertyConfignStudenBeanUsgJavaConfiguratnFileAndPropertiesFile createStudent1() {

        P8_PrimitiveNonPrimitivePropertyConfignStudenBeanUsgJavaConfiguratnFileAndPropertiesFile stud1 =
                new P8_PrimitiveNonPrimitivePropertyConfignStudenBeanUsgJavaConfiguratnFileAndPropertiesFile();

        stud1.setName(name1);
        stud1.setRollno(rollno1);
        stud1.setMobileNo(mbNo1);
        stud1.setSubjectAndMark(subjAndMark1);

        return stud1;
    }


    // Student 2 Bean Creation and Property Initialization

    @Bean(name = "studObj2")
    public P8_PrimitiveNonPrimitivePropertyConfignStudenBeanUsgJavaConfiguratnFileAndPropertiesFile createStudent2() {

        P8_PrimitiveNonPrimitivePropertyConfignStudenBeanUsgJavaConfiguratnFileAndPropertiesFile stud2 =
                new P8_PrimitiveNonPrimitivePropertyConfignStudenBeanUsgJavaConfiguratnFileAndPropertiesFile();

        stud2.setName(name2);
        stud2.setRollno(rollno2);
        stud2.setMobileNo(mbNo2);
        stud2.setSubjectAndMark(subjAndMark2);

        return stud2;
    }
 // Constructor-Based Initialization

    /*
     * Instead of initializing Student Bean properties using setter
     * methods, we can initialize all properties through a
     * parameterized constructor while creating the object.
     */

    /*
    @Bean(name = "studObj3")
    public P8_PrimitiveNonPrimitivePropertyConfignStudenBeanUsgJavaConfiguratnFileAndPropertiesFile createStudent3() {

        P8_PrimitiveNonPrimitivePropertyConfignStudenBeanUsgJavaConfiguratnFileAndPropertiesFile stud3 =
                new P8_PrimitiveNonPrimitivePropertyConfignStudenBeanUsgJavaConfiguratnFileAndPropertiesFile(
                        name1, rollno1, mbNo1, subjAndMark1);

        return stud3;
    }
    */

}
