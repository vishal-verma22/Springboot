
package Lec5_BeanLifeCycle_DifferentWayToCreateTheObjectAndInitilizeInstanceVariable;

import javax.annotation.PostConstruct;
/*
 * Bean Initialization Method using @PostConstruct
 *
 * -> @PostConstruct annotation method ke upar lagate hain.
 * -> Spring automatically is method ko call karta hai.
 * -> Ye method Property Population complete hone ke baad execute hota hai.
 * -> Is method mein instance variables ko initialize ya modify kar sakte hain.
 ==================================================================
 * Bean Destruction Method using @PreDestroy
 *
 * -> @PreDestroy annotation destruction method ke upar lagate hain.
 * -> Spring automatically Container close hone par
 *    Singleton Bean destruction se pehle is method ko call karta hai.
 * -> Is method mein cleanup logic execute kar sakte hain.
 */
import javax.annotation.PreDestroy;

// Instance Variables
public class P11_StudentBeanClassAndCreatedPreDestoryAnnotation {

	// Instance Variables
	int id;
	String name;
	String gender;
	String state;
	int mobileNo;

	/*
	 * Setter Methods
	 *
	 * -> Used to set values to instance variables. -> Spring Container internally
	 * calls these methods according to the Property Tags defined in XML.
	 */

	public void setId(int id) {
		this.id = id;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public void setState(String state) {
		this.state = state;
	}

	public void setMobileNo(int mobileNo) {
		this.mobileNo = mobileNo;
	}

	// Display Method
	public void display() {

		System.out.println("Id: " + id);
		System.out.println("Name: " + name);
		System.out.println("Gender: " + gender);
		System.out.println("State: " + state);
		System.out.println("Mobile No: " + mobileNo);
	}

	@PostConstruct
	public void InitilizingStudObj() {
		id = 06;
		name = "Ansh Lot";
		gender = "male";
		state = "ghansoli";
		mobileNo = 00035;

	}

	@PreDestroy
	public void DestoryingStudObj() {
		System.out.println("@PreDestroy method invoked");
		id = 0;
		name = "";
		gender = "";
		state = "";
		mobileNo = 0;

	}

}
