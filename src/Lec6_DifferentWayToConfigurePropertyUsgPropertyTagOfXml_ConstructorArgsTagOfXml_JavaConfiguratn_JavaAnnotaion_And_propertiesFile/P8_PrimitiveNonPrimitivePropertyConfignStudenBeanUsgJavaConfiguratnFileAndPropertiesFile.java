
package Lec6_DifferentWayToConfigurePropertyUsgPropertyTagOfXml_ConstructorArgsTagOfXml_JavaConfiguratn_JavaAnnotaion_And_propertiesFile;

import java.util.List;
import java.util.Map;

/*
 * Student Bean class containing primitive and non-primitive
 * instance variables.
 *
 * 1. Primitive properties:
 *    String name and int rollno.
 *
 * 2. Non-primitive properties:
 *    List<Integer> mobileNo and Map<String, Integer> subjectAndMark.
 *
 * 3. Provides a parameterized constructor (optional) and setter
 *    methods to initialize the instance variables.
 *
 * 4. Provides getter methods to access the instance variable values.
 *
 * 5. Provides a display() method to display the complete student details.
 */

public class P8_PrimitiveNonPrimitivePropertyConfignStudenBeanUsgJavaConfiguratnFileAndPropertiesFile {

    private String name;
    private int rollno;
    private List<Integer> mobileNo;
    private Map<String, Integer> subjectAndMark;

    // If we want to initialize property values through constructor

    /*
    P8_PrimitiveNonPrimitivePropertyConfignStudenBeanUsgJavaConfiguratnFileAndPropertiesFile(
            String name, int rollno, List<Integer> mobileNo,
            Map<String, Integer> subjectAndMark) {

        this.name = name;
        this.rollno = rollno;
        this.mobileNo = mobileNo;
        this.subjectAndMark = subjectAndMark;
    }
    */

    public List<Integer> getMobileNo() {
        return mobileNo;
    }

    public void setMobileNo(List<Integer> mobileNo) {
        this.mobileNo = mobileNo;
    }

    public Map<String, Integer> getSubjectAndMark() {
        return subjectAndMark;
    }

    public void setSubjectAndMark(Map<String, Integer> subjectAndMark) {
        this.subjectAndMark = subjectAndMark;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getRollno() {
        return rollno;
    }

    public void setRollno(int rollno) {
        this.rollno = rollno;
    }

    // Method to display student details

    public void display() {

        System.out.println("Name: " + name);
        System.out.println("RollNo: " + rollno);
        System.out.println("MobileNo: " + mobileNo);
        System.out.println("Subject And Marks: " + subjectAndMark);

    }

}
