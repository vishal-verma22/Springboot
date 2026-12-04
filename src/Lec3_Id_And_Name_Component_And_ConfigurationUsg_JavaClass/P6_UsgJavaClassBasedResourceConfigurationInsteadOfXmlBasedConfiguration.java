package Lec3_Id_And_Name_Component_And_ConfigurationUsg_JavaClass;

public class P6_UsgJavaClassBasedResourceConfigurationInsteadOfXmlBasedConfiguration {
	
	String name;
	int rollno;
	String branch;
	
	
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
	public String getBranch() {
		return branch;
	}
	public void setBranch(String computer) {
		this.branch = computer;
	}
	
	
	void display() {
		
		System.out.println("Name:"+name);
		System.out.println("Branch:"+branch);
		System.out.println("Rollno:"+rollno);

	}
	
	

}
