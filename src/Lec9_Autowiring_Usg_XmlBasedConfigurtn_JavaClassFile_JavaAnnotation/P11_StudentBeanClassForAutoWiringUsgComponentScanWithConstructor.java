package Lec9_Autowiring_Usg_XmlBasedConfigurtn_JavaClassFile_JavaAnnotation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

// student bean class
/*
 * NOTE:
 *
 * 1. Here, we have used Setter Method-based Dependency Injection using
 *    @Autowired annotation with Java-based configuration & Annotation.
 *
 * 2. Jab hum @Autowired annotation setter method par lagate hain,
 *    toh Spring setter method ke parameter ka data type check karta hai
 *    aur usi data type ka matching Bean (object) find karke inject kar deta hai.
 *
 *    Example: Address parameter → Address type ka Bean.
 *
 *    NOTE: Ye XML-based Autowiring ke byType mode ke similar hai.
 *
 * 3. Yahan Student class ke setAddress() setter method ke upar
 *    @Autowired annotation lagaya hai.
 *
 * 4. Spring matching Address Bean ko identify karke internally
 *    setAddress() setter method ko call karta hai aur dependency inject karta hai.
 *
 * 5. Setter Method-based Dependency Injection mein setter method required hai.
 *
 * 6. Agar hum setAddress() setter method define nahi karte,
 *    toh Spring dependency inject nahi kar payega.
 *
 * 7. Setter method ke andar humne print statement add kiya hai
 *    taaki verify kar sakein ki Spring internally setter method call kar raha hai.
 *
 */

@Component("studObj")
public class P11_StudentBeanClassForAutoWiringUsgComponentScanWithConstructor {

	@Value("Manisha")
	private String name;
	
	@Value("23")

	private int rollNo;

	@Autowired
	private P11_AddressBeanClassForAutoWiringUsgComponentScanWithField address;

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

	public P11_AddressBeanClassForAutoWiringUsgComponentScanWithField getAddress() {
		System.out.println("In Java-based field injection, the setter method is not called internally.");
		return address;
	}

	public void setAddress(
			P11_AddressBeanClassForAutoWiringUsgComponentScanWithField address) {
		System.out.println("Setter method is called");
		this.address = address;
	}

	public void display() {
		System.out.println("Student details");
		System.out.println("Name :" + name);
		System.out.println("Rollno :" + rollNo);
		System.out.println("Address =>" + address);
	}
}
