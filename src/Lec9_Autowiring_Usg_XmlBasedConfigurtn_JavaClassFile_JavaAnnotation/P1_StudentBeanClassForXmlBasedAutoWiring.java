package Lec9_Autowiring_Usg_XmlBasedConfigurtn_JavaClassFile_JavaAnnotation;

public class P1_StudentBeanClassForXmlBasedAutoWiring {
	private String name;
	private int rollNo;
	private P1_AddressBeanClassForXmlBasedAutoWiring address;
	
	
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
	public P1_AddressBeanClassForXmlBasedAutoWiring getAddress() {
		return address;
	}
	public void setAddress(P1_AddressBeanClassForXmlBasedAutoWiring address) {
		this.address = address;
	}
	

	public void display() {
		
		System.out.println("Student details");

		System.out.println("Name :"+name);
		System.out.println("Rollno :"+rollNo);
		System.out.println("Address =>"+address);


		
	}
	

}
