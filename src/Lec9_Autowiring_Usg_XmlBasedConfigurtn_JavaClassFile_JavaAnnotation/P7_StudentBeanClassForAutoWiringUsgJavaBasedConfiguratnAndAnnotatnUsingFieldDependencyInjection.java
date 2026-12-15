package Lec9_Autowiring_Usg_XmlBasedConfigurtn_JavaClassFile_JavaAnnotation;

import org.springframework.beans.factory.annotation.Autowired;

// student bean class
/* 1. Here, we have used Field-based Dependency Injection using
 *    @Autowired annotation with Java-based configuration & Annotation.
 *  
  NOTE:
 * In case of Field-based Dependency Injection using
 * @Autowired annotation with Java-based configuration & Annotation,
 * Spring does not internally call the setter method.
   So, even if we do not write a setter method, Field-based Dependency
 * Injection will work properly..
 *
 * WORKING:
 * 2. Jab hum @Autowired annotation ka use field, setter method ya constructor par karte hain,
 *    toh Spring us field ya method y constructor ke parameter ka data type check karta hai aur usi data type
 *    ka matching Bean (object) find karke inject kar deta hai.
 *    Example: Address field → Address type ka Bean.
 *    
 *    NOTE: Ye XML-based Autowiring ke byType mode ke similar hai.
 *====================================================================================================
 *
 * 2. Yahan Student class ki address property ke upar @Autowired annotation
 *    lagaya hai.
 *
 * 3. Jaise hi hum dependency wali field ke upar @Autowired lagate hain,
 *    Spring automatically us field ke data type ke according matching
 *    Bean ko detect karta hai aur usmein inject kar deta hai.
 *
 * 4. For example, yahan address field ka type Address class hai,
 *    isliye Spring Container matching Address Bean ko identify karke
 *    directly address field mein inject karta hai.
 *
 * 5. XML-based Autowiring mein hum byName aur byType modes specify karte hain,
 *    lekin annotation-based Autowiring mein @Autowired type ke basis par
 *    matching Bean detect karta hai.
 *
 * 6. Field-based Dependency Injection mein setter method ki need nahi hoti,
 *    kyunki Spring Reflection ka use karke directly field mein dependency
 *    inject karta hai.
 *
 * 7. Isliye agar hum setAddress() setter method define nahi bhi karte,
 *    tab bhi Field-based Dependency Injection properly work karega.
 *
 */
public class P7_StudentBeanClassForAutoWiringUsgJavaBasedConfiguratnAndAnnotatnUsingFieldDependencyInjection {

	private String name;
	private int rollNo;

	@Autowired // Doing autowiring at field (property)
	private P7_AddressBeanClassForAutoWiringUsgJavaBasedConfiguratnAndAnnotatnUsingFieldDependencyInjection address;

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

	public P7_AddressBeanClassForAutoWiringUsgJavaBasedConfiguratnAndAnnotatnUsingFieldDependencyInjection getAddress() {
		System.out.println("In Java-based field injection, the setter method is not called internally.");
		return address;
	}

	public void setAddress(P7_AddressBeanClassForAutoWiringUsgJavaBasedConfiguratnAndAnnotatnUsingFieldDependencyInjection address) {
		this.address = address;
	}

	public void display() {
		System.out.println("Student details");
		System.out.println("Name :" + name);
		System.out.println("Rollno :" + rollNo);
		System.out.println("Address =>" + address);
	}
}
