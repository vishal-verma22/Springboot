package Lec9_Autowiring_Usg_XmlBasedConfigurtn_JavaClassFile_JavaAnnotation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

//student bean class

/*
* NOTE:
*
* 1. Here, we have used Constructor-based Dependency Injection
*    with Component Scanning.
*
* 2. @Component annotation ka use karke Student class ko
*    Spring Bean ke roop mein register kiya hai.
*
* 3. @Value annotation ka use karke constructor parameters
*    name aur rollNo ki values configure ki hain.
*
* 4. Student class ke constructor mein Address class ka
*    object parameter ke roop mein pass kiya hai.
*
* 5. Spring constructor parameter ka data type check karta hai
*    aur matching Address Bean find karke constructor ke through
*    dependency inject karta hai.
*
* 6. Constructor-based Dependency Injection mein dependency
*    inject karne ke liye setter method required nahi hai.
*
* 7. Spring 4.3 onwards, agar class mein only one constructor
*    available hai, toh @Autowired annotation optional hai.
*    @Component
public class Student {

    private String name;
    private Address address;

    public Student() {
    }

    @Autowired
    public Student(
            @Value("Vishal") String name,
            Address address) {

        this.name = name;
        this.address = address;
    }
}
*
* 8. @ComponentScan ke through Spring Student aur Address classes
*    ko scan karke unke Beans automatically create aur register karta hai.
*
* 9. Agar class mein multiple constructors available hain, toh
*    jis constructor ke through Dependency Injection karna hai,
*    uske upar @Autowired annotation specify kar sakte hain.
*
* 10. @Autowired annotation Spring ko batata hai ki dependency
*     injection ke liye kaunsa constructor use karna hai.
*
* NOTE:
* Single constructor hone par @Autowired optional hai,
* lekin multiple constructors hone par constructor selection
* ke liye @Autowired ka use karna chahiye.
*/



@Component("studentObj")
public class P12_StudentBeanClassForAutoWiringUsgComponentScanWithConstructor {

	private String name;

	private int rollNo;

	private P12_AddressBeanClassForAutoWiringUsgComponentScanWithConstructor address;

	/*
	 * P12_StudentBeanClassForAutoWiringUsgComponentScanWithConstructor(@Value(
	 * "Manisha") String name,
	 * 
	 * @Value("23") int rollNo,
	 * P12_AddressBeanClassForAutoWiringUsgComponentScanWithConstructor address) {
	 * 
	 * this.address = address; this.name = name; this.rollNo = rollNo;
	 * 
	 * }
	 * 
	 */

	// Or we can also specify @Autowired on the constructor

	/*
	 * @Autowired
	  P12_StudentBeanClassForAutoWiringUsgComponentScanWithConstructor(
	 * 
	 * @Value("vishal") String name,
	 * 
	 * @Value("2") int rollNo,
	 * P12_AddressBeanClassForAutoWiringUsgComponentScanWithConstructor address) {
	 * 
	 * this.address = address; this.name = name; this.rollNo = rollNo; }
	 */

	
	// Or we can also specify @Autowired in the constructor

	P12_StudentBeanClassForAutoWiringUsgComponentScanWithConstructor(@Value("vishal") String name,
			@Value("2") int rollNo,
			@Autowired P12_AddressBeanClassForAutoWiringUsgComponentScanWithConstructor address) {

		this.address = address;
		this.name = name;
		this.rollNo = rollNo;

	}

	public void display() {
		System.out.println("Student details");
		System.out.println("Name :" + name);
		System.out.println("Rollno :" + rollNo);
		System.out.println("Address =>" + address);
	}
}
