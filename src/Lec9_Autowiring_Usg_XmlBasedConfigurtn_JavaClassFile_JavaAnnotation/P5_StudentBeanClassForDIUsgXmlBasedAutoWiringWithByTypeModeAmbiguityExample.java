package Lec9_Autowiring_Usg_XmlBasedConfigurtn_JavaClassFile_JavaAnnotation;

//Student bean class

public class P5_StudentBeanClassForDIUsgXmlBasedAutoWiringWithByTypeModeAmbiguityExample {

	private String name;
	private int rollNo;
	private P2_SubjectBeanClassForDIUsgXmlBasedAutoWiringWithByNameMode subject;

// Created two dependency properties of the same data type 
//to demonstrate ambiguity in byType autowiring.

	private P2_AddressBeanClassForDIUsgXmlBasedAutoWiringWithByNameMode address1;
	private P2_AddressBeanClassForDIUsgXmlBasedAutoWiringWithByNameMode address2;

	public P2_AddressBeanClassForDIUsgXmlBasedAutoWiringWithByNameMode getAddress1() {
		return address1;
	}

	public void setAddress1(P2_AddressBeanClassForDIUsgXmlBasedAutoWiringWithByNameMode address1) {
		this.address1 = address1;
	}

	public P2_AddressBeanClassForDIUsgXmlBasedAutoWiringWithByNameMode getAddress2() {
		return address2;
	}

	public void setAddress2(P2_AddressBeanClassForDIUsgXmlBasedAutoWiringWithByNameMode address2) {
		this.address2 = address2;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getRollNo() {
		return rollNo;
	}

	public void setRollNo(int rollNo) {
		this.rollNo = rollNo;
	}

	public P2_SubjectBeanClassForDIUsgXmlBasedAutoWiringWithByNameMode getSubject() {
		return subject;
	}

	public void setSubject(P2_SubjectBeanClassForDIUsgXmlBasedAutoWiringWithByNameMode subject) {
		this.subject = subject;
	}

	public void display() {

		System.out.println("Student details");

		System.out.println("Name :" + name);
		System.out.println("Rollno :" + rollNo);
		System.out.println("Address =>" + address1);

		System.out.println("Subject =>" + subject);

	}

}
