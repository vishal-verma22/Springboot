package Lec9_Autowiring_Usg_XmlBasedConfigurtn_JavaClassFile_JavaAnnotation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

// student bean class

/*
 * NOTE:
 *
 * 1. Here, we have used Field-based Dependency Injection using
 *    @Autowired annotation with Component Scanning.
 *
 * 2. @Component annotation ka use karke Student class ko
 *    Spring Bean ke roop mein register kiya hai.
 *
 * 3. @Value annotation ka use karke name aur rollNo properties
 *    ki values directly inject ki hain.
 *
 * 4. Yahan Student class ki address property par @Autowired
 *    annotation use kiya hai.
 *
 * 5. Spring address field ka data type check karta hai aur
 *    matching Address Bean find karke directly field mein inject karta hai.
 *
 * 6. Field-based Dependency Injection mein Spring Reflection ka use
 *    karke directly field mein dependency inject karta hai.
 *
 * 7. Isliye dependency injection ke liye setter method required nahi hai
 *    aur Spring internally setter method call nahi karta.
 *
 * 8. @ComponentScan ke through Spring is class ko scan karke
 *    Student Bean automatically create aur register karta hai.
 */


@Component("studObj")
public class P11_StudentBeanClassForAutoWiringUsgComponentScanWithField {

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
