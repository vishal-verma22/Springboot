package Lec9_Autowiring_Usg_XmlBasedConfigurtn_JavaClassFile_JavaAnnotation;

//Student bean class

public class P2_StudentBeanClassForDIUsgXmlBasedAutoWiringWithByNameMode {
	
	private String name;
	private int rollNo;
	private P2_AddressBeanClassForDIUsgXmlBasedAutoWiringWithByNameMode address;
	private P2_SubjectBeanClassForDIUsgXmlBasedAutoWiringWithByNameMode subject;

	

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

	

	public P2_AddressBeanClassForDIUsgXmlBasedAutoWiringWithByNameMode getAddress() {
		return address;
	}
	public void setAddress(P2_AddressBeanClassForDIUsgXmlBasedAutoWiringWithByNameMode address) {
		this.address = address;
	}
	public P2_SubjectBeanClassForDIUsgXmlBasedAutoWiringWithByNameMode getSubject() {
		return subject;
	}
	public void setSubject(P2_SubjectBeanClassForDIUsgXmlBasedAutoWiringWithByNameMode subject) {
		this.subject = subject;
	}
	public void display() {
		
		System.out.println("Student details");

		System.out.println("Name :"+name);
		System.out.println("Rollno :"+rollNo);
		System.out.println("Address =>"+address);
		System.out.println("Subject =>"+subject);



		
	}
	

}
