package Lec6_DifferentWayToConfigurePropertyUsgPropertyTagOfXml_ConstructorArgsTagOfXml_JavaConfiguratn_JavaAnnotaion_And_propertiesFile;

import java.util.List;
import java.util.Map;

// student bean class

//PS:
//Program to demonstrate the configuration of primitive and
//non-primitive (List, Map, etc.) properties using XML
//<constructor-arg> tag.

//List and Map are non-primitive data types here.



public class P7_PrimitiveNonPrimitivePropertyConfignStudenBeanUsgJavaConfiguratnFile {

	private String name;
	private int rollno;
	private List<Integer> mobileNo;
	private Map<String, Integer> subjectAndMark;

	// if we want to initlize from constructor
	P7_PrimitiveNonPrimitivePropertyConfignStudenBeanUsgJavaConfiguratnFile(String name, int rollno,
			List<Integer> mobileNo, Map<String, Integer> subjectAndMark) {

		this.name = name;
		this.rollno = rollno;
		this.mobileNo = mobileNo;
		this.subjectAndMark = subjectAndMark;

	}
	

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

	public void display() {
		System.out.println("Name:" + name);
		System.out.println("RollNo:" + rollno);
		System.out.println("MobileNo:" + mobileNo);
		System.out.println("Subject And marks:" + subjectAndMark);

	}

}
