
package Lec8_P_And_C_Namespace_In_Spring_XML_Configuration;

// student info bean class 
import java.util.List;

public class P4_StudentInfoBeanclass {

	private String name;
	private String rollNo;
	private List<Integer> marks;
	private List<String> subjects;
	private String admissionYear;
	private String scholarshipStatus;
	private String feesPaid;

	// ==================== PARAMETERIZED CONSTRUCTOR ====================

	public P4_StudentInfoBeanclass(String name, String rollNo, List<Integer> marks, List<String> subjects,
			String admissionYear, String scholarshipStatus, String feesPaid) {

		this.name = name;
		this.rollNo = rollNo;
		this.marks = marks;
		this.subjects = subjects;
		this.admissionYear = admissionYear;
		this.scholarshipStatus = scholarshipStatus;
		this.feesPaid = feesPaid;
	}

	public P4_StudentInfoBeanclass(String name, String rollNo,

			String admissionYear, String scholarshipStatus, List<Integer> marks, List<String> subjects,
			String feesPaid) {

		this.name = name;
		this.rollNo = rollNo;
		this.marks = marks;
		this.subjects = subjects;
		this.admissionYear = admissionYear;
		this.scholarshipStatus = scholarshipStatus;
		this.feesPaid = feesPaid;
	}

	// ==================== GETTERS AND SETTERS ====================

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getRollNo() {
		return rollNo;
	}

	public void setRollNo(String rollNo) {
		this.rollNo = rollNo;
	}

	public List<Integer> getMarks() {
		return marks;
	}

	public void setMarks(List<Integer> marks) {
		this.marks = marks;
	}

	public List<String> getSubjects() {
		return subjects;
	}

	public void setSubjects(List<String> subjects) {
		this.subjects = subjects;
	}

	public String getAdmissionYear() {
		return admissionYear;
	}

	public void setAdmissionYear(String admissionYear) {
		this.admissionYear = admissionYear;
	}

	public String getScholarshipStatus() {
		return scholarshipStatus;
	}

	public void setScholarshipStatus(String scholarshipStatus) {
		this.scholarshipStatus = scholarshipStatus;
	}

	public String getFeesPaid() {
		return feesPaid;
	}

	public void setFeesPaid(String feesPaid) {
		this.feesPaid = feesPaid;
	}

	// ==================== DISPLAY METHOD ====================

	public void displayStudentInfo() {

		System.out.println("Student Name       : " + name);
		System.out.println("Roll Number        : " + rollNo);
		System.out.println("Marks              : " + marks);
		System.out.println("Subjects           : " + subjects);
		System.out.println("Admission Year     : " + admissionYear);
		System.out.println("Scholarship Status : " + scholarshipStatus);
		System.out.println("Fees Paid          : " + feesPaid);
	}
}
