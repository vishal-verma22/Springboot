package Lec4B_PgrmToUse_AnnotaionBasedConfiguration_Using_Component_Annotation_beanScope_Attribute_And_Annotaion;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/*Java bean class 
 * 
 * 
 */

@Component 
public class P1_StudentJavaBeanClassUsingComponentAnnotation {

	int studentId;

	String studentName;

	int studentAge;

	String studentBranch;

	String studentCollege;
	public int getStudentId() {
		return studentId;
	}

	@Value("01")
	public void setStudentId(int studentId) {
		this.studentId = studentId;
	}
	public String getStudentName() {
		return studentName;
	}
	@Value("Ramesh verma")
	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}

	public int getStudentAge() {
		return studentAge;
	}

	@Value("33")
	public void setStudentAge(int studentAge) {
		this.studentAge = studentAge;
	}

	public String getStudentBranch() {
		return studentBranch;
	}
	@Value("IOT")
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
