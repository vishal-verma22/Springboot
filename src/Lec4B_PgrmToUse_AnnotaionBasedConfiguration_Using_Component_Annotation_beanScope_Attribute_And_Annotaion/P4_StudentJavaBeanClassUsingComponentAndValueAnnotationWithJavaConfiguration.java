package Lec4B_PgrmToUse_AnnotaionBasedConfiguration_Using_Component_Annotation_beanScope_Attribute_And_Annotaion;
/*
 * This is a Java Bean class representing Student details.
 *
 * It contains four properties:
 * 1. name
 * 2. branch
 * 3. id
 * 4. div
 *
 * It uses @Component annotation to make this class a
 * Spring-managed Bean and @Value annotation to inject
 * values into its properties using setter methods.
 */

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("studObj")
public class P4_StudentJavaBeanClassUsingComponentAndValueAnnotationWithJavaConfiguration {

	String name;
	String branch;
	int id;
	String div;

	public String getName() {
		return name;
	}
	
	@Value("sanika")
	public void setName(String name) {
		this.name = name;
	}

	public String getBranch() {
		return branch;
	}

	
	@Value("CA")
public void setBranch(String branch) {
		this.branch = branch;
	}

	public int getId() {
		return id;
	}

	
	@Value("11")
public void setId(int id) {
		this.id = id;
	}

	public String getDiv() {
		return div;
	}

	
	@Value("AA")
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
