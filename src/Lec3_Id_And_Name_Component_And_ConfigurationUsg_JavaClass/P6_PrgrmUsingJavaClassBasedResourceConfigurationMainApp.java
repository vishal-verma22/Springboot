package Lec3_Id_And_Name_Component_And_ConfigurationUsg_JavaClass;

/*
 *=======================================================================================
 * P6: Program to Demonstate Java-Based Configuration Instead of XML-Based Configuration
 *====================================================================================
 *
 * PS:
 *
 * Create a Spring application using Java-Based Configuration
 * instead of XML-Based Configuration.
 *
 * Demonstrate how to create and configure Spring Beans using
 * @Configuration and @Bean annotations.
 *
 * Also demonstrate how to retrieve Beans from the Spring
 * Container using default Bean names and custom Bean names.
 *
 

===========================================================
 1. What is Java-Based Configuration Class?
===========================================================

Java-Based Configuration Class ek normal Java class hoti hai
jiske andar hum Spring Beans ko configure karte hain.

XML-Based Configuration mein hum XML resource file create
karke uske andar <bean> tag ka use karke Bean define karte the.

Lekin Java-Based Configuration mein XML file ki jagah hum
Java class create karte hain aur annotations ka use karke
Beans define karte hain.


===========================================================
 2. How to Create Java-Based Configuration?
===========================================================

Java-Based Configuration ke liye mainly 2 annotations use
kiye jaate hain:


1)@Configuration  Annotation --> Class Level

2)@Bean Annotation           --> Method Level

 
 *---------------------------------
 * 1) @Configuration Annotation
 *---------------------------------
 *
 * - Ye annotation class level par use hota hai.
 * - Isse Spring ko pata chalta hai ki ye class
 *   Configuration Class hai.
 * - Is class ke andar hum Spring Beans configure karte hain.
 * 	 Example:
 * 		@Configuration
 * 		public class MyConfiguration { }


 *----------------------
 * 2) @Bean Annotation
 *----------------------
 *
 * - Ye annotation method level par use hota hai.
 * - Isse Spring ko pata chalta hai ki is method se return
 *   hone wale object ko Spring Container mein Bean ke
 *   roop mein register karna hai.
 *
 * - Is method ke andar hum object create karke configure
 *   karte hain aur return karte hain.
 *
 * 	 Example:
		@Bean
 * 		public Student createStudent() {	
 * 			Student s = new Student();
 * 			return s;
		}



//===========================================================
// 3. How to Call Java-Based Configuration Class?
//===========================================================

XML-Based Configuration mein hum Spring Container create
karne ke liye ClassPathXmlApplicationContext ka use karte the.

Example:

ApplicationContext container =
        new ClassPathXmlApplicationContext("beans.xml");

-Yahan hum XML resource file ka path pass karte the.
-Lekin Java-Based Configuration mein hum XML file use nahi
 kar rahe hain.
-Isliye hum AnnotationConfigApplicationContext ka use karte hain.
-Example:
	ApplicationContext container =
        new AnnotationConfigApplicationContext(MyConfiguration.class);

-Yahan MyConfiguration.class kyu pass kiya?

1) MyConfiguration hamari Java Configuration Class hai.
2) .class se hum us class ka Class object pass karte hain.
3) Spring is Configuration Class ko read karta hai aur uske
   andar defined Beans ko register karta hai.




========================================================
 4. How to Retrieve Bean from Spring Container?
=======================================================

Bean create aur register hone ke baad hum getBean() method
ka use karke Spring Container se Bean retrieve kar sakte hain.

Bean retrieve karne ke different ways hain:

1)Getting Bean Using Default Bean Name
2)Getting Bean Using Custom Name with name Attribute

---------------------------------------------
WAY 1: Getting Bean Using Default Bean Name
---------------------------------------------

@Bean
public Student createStudent() {

    return new Student();

}


-Yahan humne @Bean annotation mein koi custom name specify nahi kiya hai.
-Isliye Spring by default method name ko Bean name bana deta hai.
-Method Name : createStudent
-Bean Name   : createStudent
Calling:
	Student s = (Student) container.getBean("createStudent");



--------------------------------------------------------
 WAY 2: Getting Bean Using Custom Name with name Attribute
---------------------------------------------------------

@Bean(name = "studObj1")
public Student createStudent() {

    return new Student();

}

-Yahan humne @Bean annotation mein name attribute ka use
 karke custom Bean name diya hai.
-Bean Name : studObj1
-Calling:	
	Student s = (Student) container.getBean("studObj1");

*/


import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.ApplicationContext;

public class P6_PrgrmUsingJavaClassBasedResourceConfigurationMainApp {

    public static void main(String[] args) {

        ApplicationContext container = new AnnotationConfigApplicationContext(
                P6_JavaClassBasedResourceConfiguration.class);

        // Calling by default method name as a bean name if bean name not provided
        P6_UsgJavaClassBasedResourceConfigurationInsteadOfXmlBasedConfiguration stud1 =
                (P6_UsgJavaClassBasedResourceConfigurationInsteadOfXmlBasedConfiguration) container
                        .getBean("creatingStudObj1");

        // Calling by Bean attribute name
        P6_UsgJavaClassBasedResourceConfigurationInsteadOfXmlBasedConfiguration stud2 =
                (P6_UsgJavaClassBasedResourceConfigurationInsteadOfXmlBasedConfiguration) container
                        .getBean("studObj2");

        System.out.println("========== STUDENT 1 ==========");
        stud1.display();

        System.out.println("\n========== STUDENT 2 ==========");
        stud2.display();

        ((AnnotationConfigApplicationContext) container).close();
    }
}
