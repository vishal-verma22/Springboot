
package Lec6_DifferentWayToConfigurePropertyUsgPropertyTagOfXml_ConstructorArgsTagOfXml_JavaConfiguratn_JavaAnnotaion_And_propertiesFile;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/*
 * PS:
 * Student Bean class containing primitive and non-primitive
 * instance variables configured using Java Annotations.
 *
 * 1. Uses @Component annotation to declare this class as
 *    a Spring Bean.
 *
 * 2. Uses @Value annotation on setter methods to inject
 *    primitive and non-primitive property values.
 *
 * 3. Primitive properties:
 *    String name and int rollno.
 *
 * 4. Non-primitive properties:
 *    List<Integer> mobileNo and Map<String, Integer> subjectAndMark.
 *
 * 5. Provides setter methods to initialize the instance variables
 *    and getter methods to access their values.
 *
 * 6. Provides a display() method to display the student details.
 */

@Component("studObj")
public class P9_PrimitiveNonPrimitivePropertyConfignStudenBeanUsgJavaAnnotaion {

    private String name;
    private int rollno;
    private List<Integer> mobileNo;
    private Map<String, Integer> subjectAndMark;


    // Setter-Based Property Initialization using @Value

    @Value("Anshika")
    public void setName(String name) {
        this.name = name;
    }

    @Value("20")
    public void setRollno(int rollno) {
        this.rollno = rollno;
    }
    @Value("#{T(java.util.Arrays).asList(889885846, 32466975, 14266634, 4756985)}")
    public void setMobileNo(List<Integer> mobileNo) {
        this.mobileNo = mobileNo;
    }

    @Value("#{${subjectMark: {'DS':20, 'CS':33, 'AIML':69}} }")
    public void setSubjectAndMark(Map<String, Integer> subjectAndMark) {
        this.subjectAndMark = subjectAndMark;
    }


    // Getter Methods

    public String getName() {
        return name;
    }

    public int getRollno() {
        return rollno;
    }

    public List<Integer> getMobileNo() {
        return mobileNo;
    }

    public Map<String, Integer> getSubjectAndMark() {
        return subjectAndMark;
    }


    // Method to display student details

    public void display() {

        System.out.println("Name: " + name);
        System.out.println("RollNo: " + rollno);
        System.out.println("MobileNo: " + mobileNo);
        System.out.println("Subject And Marks: " + subjectAndMark);

    }

}
