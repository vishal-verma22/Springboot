package Lec4B_PgrmToUse_AnnotaionBasedConfiguration_Using_Component_Annotation_beanScope_Attribute_And_Annotaion;

import org.springframework.beans.factory.annotation.Value;

public class P5_StudentJavaBeanClass {
	
	String name;
	String branch;
	int id;
	String div;

	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}

	public String getBranch() {
		return branch;
	}

	
public void setBranch(String branch) {
		this.branch = branch;
	}

	public int getId() {
		return id;
	}

	
public void setId(int id) {
		this.id = id;
	}

	public String getDiv() {
		return div;
	}

	
	@Value("A")
public void setDiv(String div) {
		this.div = div;
	}

	void display() {
		System.out.println("Id: " + id);
		System.out.println("Name: " + name);
		System.out.println("Branch: " + branch);
		System.out.println("Div: " + div);

	}

}
