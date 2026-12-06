
package Lec4A_PgrmOf_MultiResourceConfiguratnFile_in_Different_WayInXml_And_javaConfigurtnFile;

public class P1_StudntPrgmOfMultipleXmlResourceConfigurationAndApplicationContext {

	int studentId;

	String studentName;

	int studentAge;

	String studentBranch;

	String studentCollege;

	public int getStudentId() {
		return studentId;
	}

	public void setStudentId(int studentId) {
		this.studentId = studentId;
	}

	public String getStudentName() {
		return studentName;
	}

	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}

	public int getStudentAge() {
		return studentAge;
	}

	public void setStudentAge(int studentAge) {
		this.studentAge = studentAge;
	}

	public String getStudentBranch() {
		return studentBranch;
	}

	public void setStudentBranch(String studentBranch) {
		this.studentBranch = studentBranch;
	}

	public String getStudentCollege() {
		return studentCollege;
	}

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
