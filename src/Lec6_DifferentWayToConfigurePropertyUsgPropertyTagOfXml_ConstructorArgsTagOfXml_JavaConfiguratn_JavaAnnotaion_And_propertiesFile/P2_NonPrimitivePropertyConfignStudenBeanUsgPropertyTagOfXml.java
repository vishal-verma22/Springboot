package Lec6_DifferentWayToConfigurePropertyUsgPropertyTagOfXml_ConstructorArgsTagOfXml_JavaConfiguratn_JavaAnnotaion_And_propertiesFile;

import java.util.List;

// student bean class
// Program to demonstrate the configuration of non-primitive (List)
// property using XML <property> tag.
//List is non primitive data type here 

public class P2_NonPrimitivePropertyConfignStudenBeanUsgPropertyTagOfXml {

	private String name;
	private int rollno;
	private double mark;
	private List<String> subject;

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

	public double getMark() {
		return mark;
	}

	public void setMark(double mark) {
		this.mark = mark;
	}

	public void setSubject(List<String> subject) {

		this.subject = subject;
	}

	public List<String> getSubject() {

		return subject;
	}

	public void display() {
		System.out.println("Name:" + name);
		System.out.println("RollNo:" + rollno);
		System.out.println("Mark:" + mark);
		System.out.println("Subject:" + subject);


	}

}
