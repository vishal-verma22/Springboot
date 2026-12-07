package Lec4B_PgrmToUse_AnnotaionBasedConfiguration_Using_Component_Annotation_beanScope_Attribute_And_Annotaion;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
/*
 * Java Bean Class:
 *
 * Is class ka purpose Student ki details store karna hai
 * aur Spring Container ke through iska Bean create aur manage karwana hai.
 *
 * @Component Annotation:
 *
 * Is program mein humne @Component annotation ka use karke
 * Bean ka custom name "studObj1" define kiya hai.
 *
 * Normally, agar hum @Component ke andar koi Bean name specify nahi karte,
 * toh Spring by default class name ke first letter ko lowercase karke
 * Bean name generate karta hai.
 *
 * Lekin is program mein humne @Component("studObj1") ka use karke
 * manually Bean name define kiya hai.
 *
 * Isliye Spring Container mein is Bean ko retrieve karne ke liye
 * hume "studObj1" Bean name ka use karna hoga.
 *
 * @Value Annotation:
 *
 * Is program mein humne @Value annotation ka use karke
 * Student ke instance variables ko values provide ki hain.
 *
 * Humne @Value annotation ko setter methods ke upar use kiya hai.
 * Jis setter method ke through jis variable mein value assign karni hai,
 * us setter method ke upar @Value annotation lagate hain.
 *
 * Spring specified value ko setter method ke parameter mein pass karta hai,
 * aur setter method us value ko respective instance variable mein assign
 * kar deti hai.
 *
 */


@Component("studObj1")   // defining bean name manually
public class P2_StudentJavaBeanClassUsingComponentAnnotationWithPassingBeanNameInComponentAnnotation {

	int studentId;

	String studentName;

	int studentAge;

	String studentBranch;

	String studentCollege;
	public int getStudentId() {
		return studentId;
	}

	@Value("02")
	public void setStudentId(int studentId) {
		this.studentId = studentId;
	}
	public String getStudentName() {
		return studentName;
	}
	@Value("vinay singh")
	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}

	public int getStudentAge() {
		return studentAge;
	}

	@Value("23")
	public void setStudentAge(int studentAge) {
		this.studentAge = studentAge;
	}

	public String getStudentBranch() {
		return studentBranch;
	}
	@Value("AIML")
	public void setStudentBranch(String studentBranch) {
		this.studentBranch = studentBranch;
	}

	public String getStudentCollege() {
		return studentCollege;
	}

	@Value("scoe")
	public void setStudentCollege(String studentCollege) {
		this.studentCollege = studentCollege;
	}

	public void display() {

		System.out.println("Student Details");
		System.out.println("Name: " + studentName);
		System.out.println("Id: " + studentId);
		System.out.println("Age: " + studentAge);
		System.out.println("Branch: " + studentBranch);
		System.out.println("College: " + studentCollege);

	}

}
