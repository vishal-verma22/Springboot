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
 *============================================================
 * 1. @Component Annotation:
 *============================================================
 *
 * @Component annotation ka use class ko Spring-managed Bean
 * ke roop mein register karne ke liye kiya jata hai.
 *
 * Spring Component Scanning ke through is class ko identify
 * karke iska object create karta hai aur Bean register karta hai.
 *
 *============================================================
 * 2. @Scope("prototype") Annotation:
 *============================================================
 *
 * @Scope annotation Bean ka scope define karta hai.
 *
 * Yahan @Scope("prototype") specify kiya hai.
 *
 * Prototype ka meaning hota hai har baar ek naya object.
 *
 * Jab bhi hum same Bean ko getBean() ke through request karte hain,
 * Spring har baar ek naya object create karke return karta hai.
 *
 * Hence, multiple getBean() requests par different objects
 * return hote hain.
 *
 *============================================================
 * 3. @Value Annotation:
 *============================================================
 *
 * @Value annotation ka use Bean ke properties mein values
 * inject karne ke liye kiya jata hai.
 *
 * Yahan humne @Value annotation ko setter methods par use kiya hai.
 *
 * @Value annotation setter method ke parameter mein value inject
 * karta hai aur setter method us value ko instance variable mein
 * assign karta hai.
 *
 * Example:
 *
 * @Value("manisha")
 * public void setName(String name) {
 *     this.name = name;
 * }
 *
 * Yahan "manisha" value name variable mein assign hogi.
 *
 * Similarly, branch, id aur div properties mein bhi values
 * inject ki gayi hain.
 *
 *============================================================
 */
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")

public class P9_StudentJavaBeanClassPrototypeScopeUsingComponentAndValueAnnotationWithXmlConfiguration {

	String name;
	String branch;
	int id;
	String div;

	public String getName() {
		return name;
	}
	
	@Value("manisha")
	public void setName(String name) {
		this.name = name;
	}

	public String getBranch() {
		return branch;
	}

	
	@Value("BAF")
public void setBranch(String branch) {
		this.branch = branch;
	}

	public int getId() {
		return id;
	}

	
	@Value("112")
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
