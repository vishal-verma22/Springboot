package Lec4B_PgrmToUse_AnnotaionBasedConfiguration_Using_Component_Annotation_beanScope_Attribute_And_Annotaion;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
/*
 *This is Java Bean Class:
 	Is class ka purpose Student ki details store karna hai
 * 	aur Spring Container ke through iska Bean create aur manage karwana hai.
 *
 * @Component Annotation:
 	@Component ek class-level annotation hai.
 *	Is annotation ko hum class ke upar lagate hain, jisse Spring Container
 * 	ko pata chalta hai ki is class ko Spring Bean ke roop mein manage karna hai.
 *
 * 	Jab Spring Component Scanning ke through is class ko find karta hai,
 * 	tab Spring Container is class ka Bean register aur create karta hai.
 *
 * 	By default, @Component se register hone wale Bean ka scope Singleton hota hai.
 * 	Isliye same Spring Container mein ek class ke liye by default
 * 	sirf ek hi Bean instance create hota hai.
 *
 * 	Lekin agar hum @Scope("prototype") ka use karte hain,
 * 	toh same class ke multiple Bean instances create kar sakte hain.
 *
 * @Value Annotation:
 *
 * 	@Value ek field-level, method-level aur constructor parameter-level
 * 	annotation hai.
 * 	Is program mein humne @Value annotation ka use setter methods ke upar
 * 	kiya hai, kyunki hume setter methods ke through variables mein
 * 	values assign karni hain.
 *
 * 	Jis setter method ke through jis variable mein value set karni hoti hai,
 * 	us setter method ke upar @Value annotation lagate hain.
 *
 * Example:
 *
 * @Value("01")
 * public void setStudentId(int studentId) {
 *     this.studentId = studentId;
 * }
 *
 * Yahan @Value("01") Spring ko value provide karta hai,
 * aur Spring is value ko setter method ke parameter mein pass karta hai.
 * Setter method us value ko respective instance variable mein assign kar deti hai.
 *
 * Isi tarah humne Student ke Name, Age, Branch aur College ke liye
 * bhi @Value annotation ka use kiya hai.
 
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
