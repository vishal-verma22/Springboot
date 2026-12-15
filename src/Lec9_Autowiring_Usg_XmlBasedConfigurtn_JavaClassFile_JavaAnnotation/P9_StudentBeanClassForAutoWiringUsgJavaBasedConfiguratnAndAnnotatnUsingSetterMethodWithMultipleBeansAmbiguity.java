package Lec9_Autowiring_Usg_XmlBasedConfigurtn_JavaClassFile_JavaAnnotation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;

// student bean class
/*
 * AMBIGUITY AND ITS RESOLUTION USING @Qualifier:
 *
 * 1. Yahan Java Configuration class mein same Address type ke
 *    do Beans (addressObj1 aur addressObj2) create kiye hain.
 *
 * 2. Student class mein Address type ki ek dependency hai,
 *    jise Spring @Autowired annotation ke through inject karta hai.
 *
 * 3. Jab Spring Address type ka matching Bean find karta hai,
 *    toh usse addressObj1 aur addressObj2 dono Beans milte hain.
 *
 * 4. Ab Spring decide nahi kar pata ki in dono Beans mein se
 *    kaunsa Bean inject karna hai.
 *
 * 5. Isliye Spring NoUniqueBeanDefinitionException throw karta hai.
 *
 * RESOLVING AMBIGUITY:
 *
 * 6. Ambiguity resolve karne ke liye humne setAddress() setter method
 *    par @Qualifier("addressObj2") annotation use kiya hai.
 *
 * 7. @Qualifier annotation ke andar humne addressObj2 Bean ka naam
 *    specify kiya hai, taaki Spring usi Bean ko select kare.
 *
 * 8. Ab Spring addressObj2 Bean ko identify karta hai aur internally
 *    setAddress() setter method call karke dependency inject karta hai.
 *
 * 9. Is tarah @Qualifier annotation ka use karke humne ambiguity
 *    successfully resolve kar di.
 *
 * NOTE:
 * @Qualifier specific Bean select karta hai, jabki @Primary
 * kisi ek Bean ko multiple matching Beans mein preference deta hai.
 */

public class P9_StudentBeanClassForAutoWiringUsgJavaBasedConfiguratnAndAnnotatnUsingSetterMethodWithMultipleBeansAmbiguity {

	private String name;
	private int rollNo;

	  
	private P8_AddressBeanClassForAutoWiringUsgJavaBasedConfiguratnAndAnnotatnUsingSetterDependencyInjection address;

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

	public P8_AddressBeanClassForAutoWiringUsgJavaBasedConfiguratnAndAnnotatnUsingSetterDependencyInjection getAddress() {
		System.out.println("In Java-based field injection, the setter method is not called internally.");
		return address;
	}
	 @Autowired
	 @Qualifier("addressObj2") // Doing autowiring at Setter Method
	public void setAddress(P8_AddressBeanClassForAutoWiringUsgJavaBasedConfiguratnAndAnnotatnUsingSetterDependencyInjection address) {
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
