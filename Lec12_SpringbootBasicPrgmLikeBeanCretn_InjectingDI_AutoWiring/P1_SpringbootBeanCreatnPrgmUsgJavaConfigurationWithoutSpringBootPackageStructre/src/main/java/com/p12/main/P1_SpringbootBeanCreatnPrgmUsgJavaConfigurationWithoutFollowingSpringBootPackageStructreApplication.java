
package com.p12.main;

/*
====================================================================
PS:
Basic Spring Boot program to demonstrate Bean Creation using Java-Based Configuration
without following the default Spring Boot package structure convention.

====================================================================


WITHOUT FOLLOWING SPRING BOOT CONVENTION       FOLLOWING SPRING BOOT CONVENTION

com.p12                                        com.p12
    |                                              |
    |---- main                                     |---- main
    |      |---- Main Application class            |      |
    |                                              |      |---- Main Application class
    |---- resource                                 |      |
    |      |---- Configuration class               |      |---- resource
    |                                              |      |      |---- Configuration class
    |---- beans                                    |      |
           |---- Student Bean class                |      |---- beans
                                                          |      |---- Student Bean class

=> Humne Main Application class, Configuration class aur Bean class
   ko alag-alag packages mein create kiya hai, isliye hum Spring Boot
   ki default package structure convention follow nahi kar rahe hain.

=> Aise case mein scanned packages ke bahar wali classes ko
   Spring Container mein register karne ke liye @Import ya
   @ComponentScan ka use kar sakte hain.

NOTE:
Agar hum Spring Boot ke package structure convention ko follow
karte hain, toh Main Application class ke package ke andar hi
saare packages aur subpackages create karne chahiye.

Isse Spring Boot default component scanning ke through un packages
aur subpackages ki Spring-managed classes ko automatically scan
karke Spring Container mein register kar sakta hai.

Agar hum is convention ko follow nahi karte aur classes ko
scanned packages ke bahar create karte hain, toh unhe Spring
Container mein register karne ke liye @ComponentScan ya
@Configuration class ke liye @Import ka use kar sakte hain.

====================================================================
1. @SpringBootApplication ANNOTATION
====================================================================

=> @SpringBootApplication Spring Boot ki main configuration
   annotation hai.

=> Iske andar 3 annotations ka combination hota hai:

   1. @SpringBootConfiguration
      -> Ye class ko Spring Boot configuration class batata hai.

   2. @EnableAutoConfiguration
      -> Project ki dependencies aur settings ke according
         required configurations automatically enable karta hai.

   3. @ComponentScan
      -> Packages aur unke sub-packages me components ko
         automatically search aur register karta hai.

EXAMPLE:

@SpringBootApplication
public class MainApp {

    public static void main(String[] args) {

        SpringApplication.run(MainApp.class, args);

    }
}

EXPLANATION:

1. @SpringBootApplication annotation MainApp class ke upar laga hai.
2. Isliye MainApp Spring Boot ki primary configuration class hai.
3. Iske through configuration, auto-configuration aur
   component scanning enable hoti hai.

NOTE:
Generally, Spring Boot project me @SpringBootApplication
Main Application Class ke upar lagate hain.


====================================================================
2. main() METHOD AND @SpringBootApplication
====================================================================

=> Kya main() method aur @SpringBootApplication annotation
   ek hi class me hona compulsory hai?

   NO.

=> Dono same class me bhi ho sakte hain aur separate
   classes me bhi ho sakte hain.

CASE 1: Both in Same Class

@SpringBootApplication
public class MainApp {

    public static void main(String[] args) {

        SpringApplication.run(MainApp.class, args);

    }
}

CASE 2: Both in Separate Classes

Class 1: MainMethod.java

public class MainMethod {

    public static void main(String[] args) {

        SpringApplication.run(MainApp.class, args);

    }
}

Class 2: MainApp.java

@SpringBootApplication
public class MainApp {

}

EXPLANATION:

1. MainMethod class me main() method present hai.
   Isliye Java program ka execution yahan se start hoga.

2. MainApp class par @SpringBootApplication laga hai.
   Isliye ye Spring Boot ki primary configuration class hai.

3. Component scanning MainApp ke package se start hogi,
   MainMethod ke package se nahi.

NOTE:
MainApp class me main() method hona compulsory nahi hai.


====================================================================
3. SpringApplication.run() METHOD
====================================================================

=> SpringApplication.run() method ka use Spring Boot
   application ko start karne ke liye hota hai.

SYNTAX:

SpringApplication.run(MainApp.class, args);

EXPLANATION:

1. MainApp.class:
   -> Ye primary configuration source class hai.
   -> Spring Boot is class ko process karta hai.
   -> Is class par present configuration annotations ko
      process kiya jata hai.

2. args:
   -> Ye command-line arguments ko represent karta hai.

INTERNAL WORKING:

1. Spring Application Context create karta hai.
2. Primary configuration source ko process karta hai.
3. Component scanning aur auto-configuration process karwata hai.
4. Required Beans create aur manage karta hai.
5. Spring Boot application ko start karta hai.

IMPORTANT:

SpringApplication.run() ke first argument me class pass
karne se us class ka package automatically scan nahi hota.

Scanning ka decision us class par present configuration
annotations ke according hota hai.


====================================================================
4. DEFAULT COMPONENT SCANNING
====================================================================

=> By default, Spring Boot us class ke package se component
   scanning start karta hai jis par @SpringBootApplication
   annotation laga hota hai aur us package ke sub-packages ko bhi scan karta hai.

PACKAGE STRUCTURE:

com.p12.main
    |
    |-- MainApp.java
    |
    |-- beans
    |     |
    |     |-- Student.java
    |
    |-- config
    |     |
    |     |-- SpringConfig.java
    |
    |-- service
          |
          |-- StudentService.java


com.p12.external
    |
    |-- Teacher.java
    |
    |-- beans
          |
          |-- TeacherBean.java


EXPLANATION:

a) MainApp.java
   -> com.p12.main package me present hai.
   -> Is class par @SpringBootApplication laga hai.

b) Student.java
   -> com.p12.main.beans package me present hai.
   -> Ye MainApp ke sub-package me hai.
   -> Isliye automatically scan hoga.

c) SpringConfig.java
   -> com.p12.main.config package me present hai.
   -> Ye bhi automatically scan hoga.

d) StudentService.java
   -> com.p12.main.service package me present hai.
   -> Ye bhi automatically scan hoga.

e) Teacher.java
   -> com.p12.external package me present hai.
   -> Ye MainApp ke package aur sub-packages ke bahar hai.
   -> Isliye default component scanning me include nahi hoga.

NOTE:
Component scanning ke through classes ko Bean ke roop me
register karne ke liye un par required stereotype annotations
jaise @Component, @Service, @Repository, @Controller hone chahiye.


====================================================================
5. @Configuration ANNOTATION
====================================================================

=> @Configuration annotation ka use custom configuration
   class define karne ke liye hota hai.

EXAMPLE:

@Configuration
public class TeacherConfig {

    @Bean
    public Teacher teacherObj() {

        return new Teacher();

    }
}

EXPLANATION:

1. @Configuration Spring ko batata hai ki TeacherConfig
   ek configuration class hai.

2. Is class ke andar @Bean method present hai.

3. @Bean method ke through Teacher ka Bean create hoga.

IMPORTANT:

1. @Configuration class ko configuration class banata hai.
2. @Configuration alone package scanning enable nahi karta.
3. Iske andar present @Bean methods process kiye jaate hain.


====================================================================
6. USING @ComponentScan ANNOTATION
====================================================================

=> Agar hume kisi specified package aur uske sub-packages
   ko scan karwana hai, toh @ComponentScan use karte hain.

EXAMPLE:

@Configuration
@ComponentScan(basePackages = "com.p12.external")
public class TeacherConfig {

}

EXPLANATION:

1. @Configuration TeacherConfig ko configuration class batata hai.

2. @ComponentScan Spring ko instruction deta hai ki
   com.p12.external package scan karo.

3. Is package ke saath uske sub-packages bhi scan honge.

4. Required stereotype annotations wali classes ko search
   aur Bean ke roop me register kiya jayega.

EXAMPLE WITH MULTIPLE PACKAGES:

@Configuration
@ComponentScan(basePackages = {
    "com.p12.main",
    "com.p12.external"
})
public class TeacherConfig {

}

EXPLANATION:

-> com.p12.main package scan hoga.
-> com.p12.external package scan hoga.
-> Dono packages ke sub-packages bhi scan honge.

NOTE:

1. @ComponentScan class level par use hota hai.
2. basePackages me hum package names specify karte hain.
3. @ComponentScan alone application ko start nahi karta.
4. Configuration class ko Spring Application Context me
   register/process karwana bhi zaroori hai.


====================================================================
7. USING @SpringBootApplication ON TeacherConfig
====================================================================

=> Kya TeacherConfig class par @SpringBootApplication
   lagane se bhi component scanning hogi?

   YES.

EXAMPLE:

package com.p12.external;

@SpringBootApplication
public class TeacherConfig {

}

MainMethod.java:

public class MainMethod {

    public static void main(String[] args) {

        SpringApplication.run(TeacherConfig.class, args);

    }
}

EXPLANATION:

1. TeacherConfig class com.p12.external package me present hai.

2. Is class par @SpringBootApplication laga hai.

3. @SpringBootApplication ke andar @ComponentScan included hai.

4. Isliye default component scanning com.p12.external
   package se start hogi.

5. Iske sub-packages bhi scan honge.

6. @EnableAutoConfiguration ki wajah se auto-configuration
   bhi enable hogi.

IMPORTANT:

Agar TeacherConfig par @SpringBootApplication laga hai,
toh alag se @ComponentScan lagane ki zaroorat nahi hai.

NOTE:
Normal projects me @SpringBootApplication Main Application
Class par hi rakhna better practice hai.


====================================================================
8. WHAT IF TeacherConfig HAS ONLY @Configuration?
====================================================================

=> Agar TeacherConfig par sirf @Configuration laga hai,
   toh kya hoga?

EXAMPLE:

TeacherConfig.java:

package com.p12.external;

@Configuration
public class TeacherConfig {

    @Bean
    public Teacher teacherObj() {

        return new Teacher();

    }
}

MainMethod.java:

public class MainMethod {

    public static void main(String[] args) {

        SpringApplication.run(TeacherConfig.class, args);

    }
}

EXPLANATION:

1. main() method se Java program execute hoga.

2. SpringApplication.run() me TeacherConfig.class pass kiya hai.

3. Spring Boot TeacherConfig ko primary configuration
   source ke roop me process karega.

4. @Configuration ki wajah se TeacherConfig ko
   configuration class ke roop me process kiya jayega.

5. Iske andar present @Bean method process hoga.

6. Teacher ka Bean create hoga.

7. Lekin com.p12.external package aur uske sub-packages ki
   automatic component scanning nahi hogi.

IMPORTANT:

Sirf @Configuration hone par package scanning enable nahi hoti.

Agar package scanning chahiye, toh @ComponentScan lagana hoga.


====================================================================
9. USING @Import ANNOTATION
====================================================================

=> Agar hume kisi particular external configuration class
   ko manually import karna hai, toh @Import use karte hain.

TeacherConfig.java:

@Configuration
public class TeacherConfig {

    @Bean
    public Teacher teacherObj() {

        return new Teacher();

    }
}

MainApp.java:

@SpringBootApplication
@Import(TeacherConfig.class)
public class MainApp {

    public static void main(String[] args) {

        SpringApplication.run(MainApp.class, args);

    }
}

EXPLANATION:

1. MainApp par @SpringBootApplication laga hai.

2. @Import(TeacherConfig.class) ke through TeacherConfig
   ko import kiya gaya hai.

3. Spring TeacherConfig ko configuration class ke roop me
   register aur process karega.

4. TeacherConfig ke andar present @Bean method process hoga.

5. Teacher ka Bean create hoga.

IMPORTANT:

1. @Import class level par use hota hai.
2. Ye particular configuration class ya component ko register
   kar sakta hai.
3. @Import kisi package ko automatically scan nahi karta.


====================================================================
10. DIFFERENCE BETWEEN ALL ANNOTATIONS AND METHOD
====================================================================

1. @SpringBootApplication:
   -> Spring Boot application ka main configuration setup.
   -> Configuration + Auto-configuration + Component scanning.

2. @Configuration:
   -> Custom configuration class define karta hai.
   -> Alone package scanning nahi karta.

3. @ComponentScan:
   -> Specified package aur uske sub-packages scan karta hai.

4. @Import:
   -> Particular configuration class ya component ko
      manually register karta hai.

5. SpringApplication.run():
   -> Primary configuration source leta hai.
   -> Spring Boot application ko start karta hai.


====================================================================
11. ANNOTATION USAGE
====================================================================

1. @SpringBootApplication -> Class Level
2. @SpringBootConfiguration -> Class Level
3. @EnableAutoConfiguration -> Class Level
4. @ComponentScan -> Class Level
5. @Import -> Class Level
6. @Configuration -> Class Level
7. @Component -> Class Level
8. @Service -> Class Level
9. @Repository -> Class Level
10. @Controller -> Class Level
11. @Bean -> Method Level


====================================================================
12. IMPORTANT POINTS TO REMEMBER
====================================================================

1. Generally, ek Spring Boot application me ek hi
   @SpringBootApplication annotation use karte hain.

2. main() method aur @SpringBootApplication same class me
   hona compulsory nahi hai.

3. main() method Java program ka entry point hota hai.

4. @SpringBootApplication configuration, auto-configuration
   aur component scanning enable karta hai.

5. SpringApplication.run() application ko start karta hai
   aur given configuration source ko process karta hai.

6. run() method ke first argument me class pass karne se
   us class ka package automatically scan nahi hota.

7. Default component scanning @SpringBootApplication wali
   class ke package se start hoti hai.

8. @Configuration alone component scanning nahi karta.

9. @ComponentScan specified package aur uske sub-packages
   ko scan karta hai.

10. @Import particular configuration class ya component
    ko register karta hai, package scan nahi karta.

11. Agar default component scanning use karni hai, toh
    component classes ko @SpringBootApplication wali class
    ke package ya uske sub-packages me rakhna chahiye.


====================================================================
13. FINAL DIFFERENCE TABLE
====================================================================

main() METHOD:
-> Java program ka execution start karta hai.

@SpringBootApplication:
-> Configuration + Auto-configuration + Component scanning.

@Configuration:
-> Configuration class define karta hai.

@ComponentScan:
-> Package scanning ka instruction deta hai.

@Import:
-> Particular class ko register karta hai.

SpringApplication.run():
-> Configuration source ko process karke Spring Boot
   application ko start karta hai.

====================================================================
*/

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Import;

import com.p12.beans.P1_StudentBeanClassForBeanCreatnUsgJavaConfigutn;
import com.p12.resource.P1_SpringConfigurationFile;

@SpringBootApplication
@Import(P1_SpringConfigurationFile.class)

// Configuration class ko manually import kar rahe hain,
// kyunki humne Spring Boot ke default package structure
// convention ko follow nahi kiya hai.

public class P1_SpringbootBeanCreatnPrgmUsgJavaConfigurationWithoutFollowingSpringBootPackageStructreApplication {

	public static void main(String[] args) {

		// Spring Boot Application ko start karna aur Container create karna

		ApplicationContext container = SpringApplication.run(
				P1_SpringbootBeanCreatnPrgmUsgJavaConfigurationWithoutFollowingSpringBootPackageStructreApplication.class, args);

		// Is tarah bhi Java-Based Configuration class ko use karke
		// Spring Container create kar sakte hain, lekin ye Spring Framework
		// ka approach hai, Spring Boot application start karne ka
		// recommended approach nahi hai.

		// ApplicationContext container =
		// new AnnotationConfigApplicationContext(P1_SpringConfigurationFile.class);

		// Spring Container se Student Bean ko retrieve karna

		P1_StudentBeanClassForBeanCreatnUsgJavaConfigutn stud1 = (P1_StudentBeanClassForBeanCreatnUsgJavaConfigutn) container
				.getBean("studObj1");

		stud1.display();
	}
}
