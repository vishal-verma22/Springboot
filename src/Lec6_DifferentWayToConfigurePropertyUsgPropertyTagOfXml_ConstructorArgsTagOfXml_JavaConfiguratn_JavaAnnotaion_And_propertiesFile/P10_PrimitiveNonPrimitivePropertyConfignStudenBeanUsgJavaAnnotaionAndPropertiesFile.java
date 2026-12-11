
package Lec6_DifferentWayToConfigurePropertyUsgPropertyTagOfXml_ConstructorArgsTagOfXml_JavaConfiguratn_JavaAnnotaion_And_propertiesFile;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Component;
/*
 *
 *
 * Program to demonstrate the configuration of primitive and
 * non-primitive properties using @Component, @PropertySource
 * and @Value annotations.
 *
 * 1. Uses @Component annotation to declare this class as
 *    a Spring Bean.
 *
 * 2. Uses @PropertySource annotation to load property values
 *    from an external Properties File.
 *
 * 3. Uses @Value annotation with ${key} placeholders to inject
 *    property values into setter methods.
 *
 * 4. Demonstrates the initialization of primitive properties
 *    such as String and int.
 *
 * 5. Demonstrates the initialization of non-primitive properties
 *    such as List<Integer> and Map<String, Integer>.
 *
 * 6. Uses Java code to convert comma-separated mobile numbers
 *    from String into List<Integer>.
 *
 * 7. Provides getter methods to access the initialized properties
 *    and a display() method to display Student details.
 */
@Component("studObj")
@PropertySource("classpath:Lec6_DifferentWayToConfigurePropertyUsgPropertyTagOfXml_ConstructorArgsTagOfXml_JavaConfiguratn_JavaAnnotaion_And_propertiesFile/P8_studentClassValueInitilizatn.properties")
public class P10_PrimitiveNonPrimitivePropertyConfignStudenBeanUsgJavaAnnotaionAndPropertiesFile {

	private String name;
	private int rollno;
	private List<Integer> mobileNo;
	private Map<String, Integer> subjectAndMark;

	// Setter-Based Property Initialization using @Value
	// Setter-Based Property Initialization using @Value

	@Value("${student1.name}")
	public void setName(String name) {
	    this.name = name;
	}

	@Value("${student1.rollno}")
	public void setRollno(int rollno) {
	    this.rollno = rollno;
	}

	@Value("${student1.mobileNo}")
	public void setMobileNo(String mobileNo) {

	    this.mobileNo = java.util.Arrays.stream(mobileNo.split(","))
	            .map(Integer::parseInt)
	            .collect(java.util.stream.Collectors.toList());
	}

	@Value("#{${student1.subjectAndMark}}")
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
