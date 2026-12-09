
package Lec5_BeanLifeCycle_DifferentWayToCreateTheObjectAndInitilizeInstanceVariable;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;

/*
 * afterPropertiesSet() Method
 *
 * -> Ye InitializingBean interface ka predefined method hai.
 * -> Is method ko use karne ke liye InitializingBean interface
 *    implement karna padta hai.
 * -> Spring Container automatically is method ko call karta hai.
 * -> Ye method Property Population complete hone ke baad execute hota hai.
 * -> Is method mein hum instance variables ko initialize ya modify kar sakte hain.
 */

// Instance Variables
public class P10_StudentBeanClassAndCreatedDestoryMethod implements InitializingBean, DisposableBean {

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

	// Initialization Method of InitializingBean Interface

	@Override
	public void afterPropertiesSet() throws Exception {
		id = 06;
		name = "Naira Lot";
		gender = "female";
		state = "Mumbai";
		mobileNo = 245860045;

	}

	// Destruction Method of DisposableBean Interface

	@Override
	public void destroy() throws Exception {
		System.out.println("destory method of DisposableBean interface executed");

		id = 0;
		name = "";
		gender = "";
		state = "";
		mobileNo = 0;

	}
}
