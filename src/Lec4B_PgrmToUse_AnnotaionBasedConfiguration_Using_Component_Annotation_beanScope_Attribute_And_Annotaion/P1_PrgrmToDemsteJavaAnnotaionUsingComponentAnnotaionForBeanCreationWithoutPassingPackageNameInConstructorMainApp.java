package Lec4B_PgrmToUse_AnnotaionBasedConfiguration_Using_Component_Annotation_beanScope_Attribute_And_Annotaion;
/*
 * PS:
 * 
 * Program to demonstrate Java Annotation using @Component annotation
 * instead of using XML configuration file or Java-based configuration class.
 * 
 *For this we only requied 2 java class 
 *	1) main class 
 *	2) java bean class in which @component is there
 * We can achieve annotation-based configuration using @Component annotation.
 *
 * @Component annotation is used at class level to indicate that
 * the class should be managed by the Spring Container as a Bean.
 * 
 * Jab hum @Component annotation ka use karte hain, tab hume
 * Bean define karne ke liye alag se configuration class banane ki
 * zarurat nahi hoti.
 * Jaise Java-based configuration mein hum @Configuration aur
 * @Bean annotations ka use karke Bean define karne ke liye
 * ek alag Java configuration class banate the.
 * 
 * Lekin jab ham @Component annotation ka use karte hai tab Hum simply us class
 * ke upar @Component annotation laga dete hain jiska object hum chahte hain ki  
 * Spring Container khud create kare aur manage kare.
 * 
 * Note:
 *
 * Annotation-based configuration ka use karte time hum
 * ClassPathXmlApplicationContext ki jagah
 * AnnotationConfigApplicationContext ka use karte hain.
 *
 * We can create the program in two ways:
 *
 * 1) Agar hum AnnotationConfigApplicationContext ke constructor
 *    mein package name pass karte hain, toh Spring automatically
 *    us package ko scan karta hai, Bean Definitions register karta hai
 *    aur container ko initialize karta hai.
 *
 *    Is case mein hume separately register() aur refresh() call
 *    karne ki zarurat nahi hoti.
 *
 * 2) Agar hum constructor mein package name pass nahi karte hain,
 *    toh hum register() method ka use karke required class ko
 *    manually register kar sakte hain aur refresh() method ka use
 *    karke container ko initialize kar sakte hain.
 *
 */

//Here, we are creating the AnnotationConfigApplicationContext

//without passing any package name or class name to its constructor.

/*
 * Note:
 * 	@Component annotation mein agar hum koi custom Bean name specify
 * 	nahi karte hain, toh Spring by default class name ko Bean name
 * 	ke roop mein use karta hai.
 *
 * 	Default Bean name class ke first letter ko lowercase karke
 * 	generate hota hai.
 *
 * Example:
 *
 * 	@Component
 * 	public class StudentJavaBeanClass {
 * 	}
 *
 * 	Is case mein default Bean name hoga:
 * 	studentJavaBeanClass
 *
 * 	Lekin agar hum @Component annotation ke andar custom Bean name
 * 	specify karte hain, toh Spring wahi name Bean name ke roop mein
 * 	use karta hai , aur hame bhi wahi jo name @componet me define kiya hai name use hi use kr ke hame call krna padta hai,
 *  agar class name se call krne ka koshish kiya toh error aayega.
 *
 * 	Example:
 *
 * @Component("studentBean")
 * public class StudentJavaBeanClass {
 * }
 *
 * Is case mein Bean name hoga:
 * studentBean 
 *
 * Bean retrieve karne ka correct way:
 *
 * context.getBean("studentBean");
 *
 */



/*
 *In Java Bean Class:
 	Is class ka purpose Student ki details store karna hai
 * 	aur Spring Container ke through iska Bean create aur manage karwana hai.
 *
 *@Component Annotation:
 	@Component ek class-level annotation hai.
 *	Is annotation ko hum class ke upar lagate hain, jisse Spring Container
 * 	ko pata chalta hai ki is class ko Spring Bean ke roop mein manage karna hai.
 *
 * 	Jab Spring Component Scanning ke through is class ko find karta hai,
 * 	tab Spring Container is class ka Bean register aur create karta hai.
 *
 * 	By default, @Component se register hone wale Bean ka scope Singleton hota hai.
 * 	Isliye same Spring Container mein ek class ke liye by default
 * 	sirf ek hi Bean instance create hota hai.
 *
 * 	Lekin agar hum @Scope("prototype") ka use karte hain,
 * 	toh same class ke multiple Bean instances create kar sakte hain.
 *
 *@Value Annotation:
 *
 * 	@Value ek field-level, method-level aur constructor parameter-level
 * 	annotation hai.
 * 	Is program mein humne @Value annotation ka use setter methods ke upar
 * 	kiya hai, kyunki hume setter methods ke through variables mein
 * 	values assign karni hain.
 *
 * 	Jis setter method ke through jis variable mein value set karni hoti hai,
 * 	us setter method ke upar @Value annotation lagate hain.
 *
 * Example:
 *
 * @Value("01")
 * public void setStudentId(int studentId) {
 *     this.studentId = studentId;
 * }
 *
 * Yahan @Value("01") Spring ko value provide karta hai,
 * aur Spring is value ko setter method ke parameter mein pass karta hai.
 * Setter method us value ko respective instance variable mein assign kar deti hai.
 *
 * Isi tarah humne Student ke Name, Age, Branch aur College ke liye
 * bhi @Value annotation ka use kiya hai.
 
 */

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class P1_PrgrmToDemsteJavaAnnotaionUsingComponentAnnotaionForBeanCreationWithoutPassingPackageNameInConstructorMainApp {

	public static void main(String args[]) {

		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext();

		// Registering Bean Class through register()
		context.register(P1_StudentJavaBeanClassUsingComponentAnnotation.class);

		// Initializing Spring Container
		context.refresh();

		// Getting Bean from Spring Container
		P1_StudentJavaBeanClassUsingComponentAnnotation std1 = (P1_StudentJavaBeanClassUsingComponentAnnotation) context
				.getBean("p1_StudentJavaBeanClassUsingComponentAnnotation"); // class name first letter is small,here p
																				// is small

		std1.display();

	}
}
