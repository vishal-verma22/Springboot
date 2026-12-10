package Lec6_DifferentWayToConfigurePropertyUsgPropertyTagOfXml_ConstructorArgsTagOfXml_JavaConfiguratn_JavaAnnotaion_And_propertiesFile;
// student bean class

public class P1_PrimitivePropertyConfignStudenBeanUsgPropertyTagOfXml {
	
	private String name;
	private int rollno;
	private double mark;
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
	
	public void display() {
		System.out.println("Name:"+name);
		System.out.println("RollNo:"+rollno);
		System.out.println("Mark:"+mark);
		
		
	}
	

}
