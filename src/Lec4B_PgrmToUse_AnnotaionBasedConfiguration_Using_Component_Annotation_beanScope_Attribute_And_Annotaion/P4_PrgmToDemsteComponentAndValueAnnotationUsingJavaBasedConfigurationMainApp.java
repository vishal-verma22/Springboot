package Lec4B_PgrmToUse_AnnotaionBasedConfiguration_Using_Component_Annotation_beanScope_Attribute_And_Annotaion;

/* PS:
 * Creating a program using Java Annotations (@Component, @Value)
 * with Java-Based Configuration(@Configuration).

==============================================
Problem: while using Java Annotations Alone
==============================================
=>Its better when we have less number of class to regiter

Hum Spring mein Java Annotations ka use karke Beans create kar sakte hain.

Lekin agar hum sirf Java Annotations ka use karte hain, toh humein har Java
class ko separately register karna padta hai ya phir AnnotationConfigApplicationContext
ke constructor mein multiple class names (.class) pass karne padte hain,
jinka object humein create karwana hai.

Example:

Agar hamare paas 100 Java classes hain aur humein un sabko Spring Container
mein register karna hai, toh humein ya toh har class ko separately register()
method ke through register karna padega ya phir constructor mein 100 classes
separately pass karni padengi.

Itni saari classes ko separately register ya constructor mein pass karna
complex aur tedious ho jayega.

Is problem ko avoid karne ke liye hum Java Annotations ke saath  (both are Recommended)
	1)XML-Based Configuration   ya 
	2)Java-Based Configuration ka use kar sakte hain.

2. Java Annotations + XML-Based Configuration:
-----------------------------------------------

=================================================
1. Java Annotations + Java-Based Configuration:
=================================================

Is approach mein hum Java Annotations ke saath Java-Based Configuration ka
use karte hain.

Ismein hum XML Configuration file ki jagah ek separate Java Configuration
class create karte hain, jismein hum Component Scanning enable karte hain.


- Sabse pehle ek separate Java Configuration class create karte hain.

- Us Java Configuration class par @Configuration annotation lagate hain.

  @Configuration annotation Spring ko indicate karta hai ki ye class
  Spring Configuration class hai, jismein Spring Beans aur Configuration
  related settings define ki ja sakti hain.


- Uske baad usi Configuration class par @ComponentScan annotation ka
  use karte hain.

  @ComponentScan annotation ka use kisi particular package ko scan karne
  ke liye kiya jata hai.


- @ComponentScan ke basePackages attribute mein us package ka naam
  provide karte hain, jismein hamari Java classes present hain aur jinhe
  hum scan karwana chahte hain.

  Example:

  @Configuration
  @ComponentScan(basePackages = "com.student")
  public class SpringConfigurationClass {

  }


- Agar hamari required Java classes different packages mein present hain,
  toh hum un packages ko do tariko se scan karwa sakte hain.


  1. Same @ComponentScan annotation mein multiple package names provide
     karke.

     Example:

     Maan lo hamare paas 3 different packages hain:

     com.student  --> Student.java
     com.teacher  --> Teacher.java
     com.employee --> Employee.java


     Java Configuration Class:

     @Configuration
     @ComponentScan(basePackages = {
         "com.student",
         "com.teacher",
         "com.employee"
     })
     public class SpringConfigurationClass {

     }

     Ismein ek hi @ComponentScan annotation ke basePackages attribute
     mein multiple package names provide kiye hain.


  2. Multiple @ComponentScan annotations ka use karke separately
     package names provide karke.

     Example:

     @Configuration
     @ComponentScan(basePackages = "com.student")
     @ComponentScan(basePackages = "com.teacher")
     @ComponentScan(basePackages = "com.employee")
     public class SpringConfigurationClass {

     }

     Ismein har package ke liye separately @ComponentScan annotation
     ka use kiya hai.

     NOTE:
     Java mein multiple @ComponentScan annotations use karne ke liye
     @ComponentScans container annotation ka use bhi kar sakte hain.


- Dono tariko mein Spring diye gaye sabhi packages ko scan karta hai.

- Un packages ke andar jitni bhi eligible classes par @Component annotation
  laga hota hai, Spring un sabhi classes ko automatically identify karke
  unke Beans register kar deta hai.

- Is tarah humein har Java class ko separately register() method se register
  karne ya AnnotationConfigApplicationContext ke constructor mein pass
  karne ki zarurat nahi padti.


- Java Configuration class ko load karne ke liye
  AnnotationConfigApplicationContext ka use karte hain.

  
================================================================================
*/
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class P4_PrgmToDemsteComponentAndValueAnnotationUsingJavaBasedConfigurationMainApp {

	public static void main(String[] args) {

		ApplicationContext context = new AnnotationConfigApplicationContext(
				P4_JavaBasedConfigurationClassUsingComponentScan.class);
		P4_StudentJavaBeanClassUsingComponentAndValueAnnotationWithJavaConfiguration std = (P4_StudentJavaBeanClassUsingComponentAndValueAnnotationWithJavaConfiguration) context
				.getBean("studObj");
		std.display();
	}

}
