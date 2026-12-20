package com.p12.main;

/*
PS:
Develop a Spring Boot program to demonstrate Bean Creation using 
Java-Based Configuration by following the default Spring Boot package structure convention.
*/

/*
=====================================================================
1. @SpringBootApplication ANNOTATION
=====================================================================

=> Definition:

   @SpringBootApplication is the main configuration annotation
   used in a Spring Boot application.

=> It is a combination of three annotations:

   1. @SpringBootConfiguration
   2. @EnableAutoConfiguration
   3. @ComponentScan


=> 1. @SpringBootConfiguration:

   -> Ye annotation class ko Spring Boot configuration class ke
      roop mein identify karta hai.

   -> Ye internally @Configuration ka specialized form hai.

   -> Iska use application ki configuration define karne ke liye
      kiya jata hai.

   Example:

   @SpringBootConfiguration
   public class MyConfiguration {
   }


=> 2. @EnableAutoConfiguration:

   -> Ye annotation Spring Boot ki Auto Configuration feature
      ko enable karta hai.

   -> Spring Boot available dependencies, classpath aur
      configuration ke according required configurations
      automatically provide karta hai.

   Example:

   -> Agar project mein Spring Web dependency available hai,
      toh Spring Boot web application ke liye required
      configurations automatically provide kar sakta hai.


=> 3. @ComponentScan:

   -> Ye annotation specified package ko scan karta hai.

   -> Scanning ke time Spring stereotype annotations wali
      classes ko identify karta hai.

   -> Example annotations:

      @Component
      @Service
      @Repository
      @Controller
      @Configuration

   Example:

   @ComponentScan(basePackages = "com.p12.main")
   public class MyConfiguration {
   }

   -> Is example mein com.p12.main package aur uske
      subpackages scan honge.


=> Combined Example:

   @SpringBootApplication
   public class MainApplication {
   }

   -> Upar likha hua annotation internally teeno annotations
      ka combined behaviour provide karta hai.


=> Important Points:

   -> Generally @SpringBootApplication ko main application
      class ke upar lagate hain.

   -> Lekin ye compulsory nahi hai ki ye annotation sirf
      main() method wali class par hi ho.

   -> Ise kisi suitable configuration class par bhi laga
      sakte hain.

   -> Default component scanning annotated class ke package
      aur uske subpackages mein hoti hai.


=====================================================================
2. @Configuration ANNOTATION
=====================================================================

=> Definition:

   @Configuration annotation is used to declare a class as
   a configuration class that contains bean definition methods.

=> Working:

   -> Spring @Configuration annotation ko process karta hai.

   -> Is class ke andar present @Bean methods ko identify
      karta hai.

   -> @Bean method se return hone wala object Spring Container
      mein Bean ke roop mein register hota hai.


=> Example:

   @Configuration
   public class SpringConfiguration {

       @Bean
       public Student studentObj() {
           return new Student();
       }
   }


=> Important Points:

   -> @Configuration alone component scanning enable nahi karta.

   -> Ye alone Spring Boot Auto Configuration bhi enable nahi karta.

   -> Iska main purpose configuration class define karna hai.


=====================================================================
3. @Bean ANNOTATION
=====================================================================

=> Definition:

   @Bean annotation is used on a method to tell Spring that
   the object returned by that method should be registered
   as a Spring Bean.


=> Example:

   @Configuration
   public class SpringConfiguration {

       @Bean
       public Student studObj() {

           Student s = new Student();
           s.setName("Vishal");

           return s;
       }
   }


=> Working:

   -> Spring @Bean method ko identify karta hai.

   -> Method execute hone par Student object return hota hai.

   -> Returned object Spring Container mein Bean ke roop
      mein register hota hai.

   -> By default, Bean ka naam method ka naam hota hai.

   -> Is example mein Bean ka naam studObj hoga.


=> Custom Bean Name Example:

   @Bean("studentBean")
   public Student studObj() {
       return new Student();
   }

   -> Ab Bean ka naam studentBean hoga.


=====================================================================
4. SpringApplication.run() METHOD
=====================================================================

=> Definition:

   SpringApplication.run() is a static method used to start
   a Spring Boot application.


=> Example:

   @SpringBootApplication
   public class MainApplication {

       public static void main(String[] args) {

           ApplicationContext container =
               SpringApplication.run(MainApplication.class, args);
       }
   }


=> Working:

   -> SpringApplication.run() Spring Boot application ko start
      karta hai.

   -> First argument mein hum class ka reference pass karte hain.

   -> MainApplication.class ko primary source ke roop mein
      register aur process kiya jata hai.

   -> Second argument mein command-line arguments pass hote hain.

   -> Spring Boot ApplicationContext create aur refresh karta hai.

   -> Application ke required Beans register aur initialize hote hain.

   -> Finally, run() ApplicationContext return karta hai.


=> Important:

   -> SpringApplication.run() ko call karne se automatically
      har package scan nahi hota.

   -> Scanning aur auto-configuration ka behaviour registered
      configuration classes aur unke annotations par depend karta hai.


=====================================================================
5. INTERNAL WORKING OF SpringApplication.run()
=====================================================================

=> Jab hum ye statement execute karte hain:
   	SpringApplication.run(MainApplication.class, args);
 	Internally conceptual flow kuch is tarah hota hai:


=> Step 1: SpringApplication.run() Call Hota Hai

   -> Spring Boot ka run() method execute hota hai.
   -> MainApplication.class primary source ke roop mein pass hoti hai.

=> Step 2: Environment Prepare Hota Hai

   -> Spring Boot application ke environment ko prepare karta hai.
   -> Application properties, profiles aur command-line
      arguments ko process karta hai.

=> Step 3: ApplicationContext Create Hota Hai

   -> Spring Boot appropriate ApplicationContext create karta hai.
   -> Ye context Beans ko manage karne ke liye responsible hota hai.


=> Step 4: Primary Source Register Hota Hai

   -> MainApplication.class ko primary configuration source
      ke roop mein register kiya jata hai.
   -> Spring configuration class aur us par present recognized
      annotations ko process karta hai.


=> Step 5: @SpringBootApplication Process Hota Hai

   -> Agar MainApplication class par @SpringBootApplication
      present hai, toh uske combined behaviours activate hote hain.

      1. @SpringBootConfiguration
      2. @EnableAutoConfiguration
      3. @ComponentScan


=> Step 6: Component Scanning Hoti Hai

   -> @ComponentScan ke through default package aur uske
      subpackages scan hote hain.

   -> Spring @Component, @Service, @Repository, @Controller
      aur @Configuration jaise annotations wali classes
      ko identify karta hai.


   Example Package Structure:

   com.p12.main
       |
       |---- MainApplication.java
       |
       |---- beans
       |       |
       |       |---- Student.java
       |
       |---- resource
               |
               |---- SpringConfiguration.java


   -> Agar MainApplication par @SpringBootApplication hai,
      toh com.p12.main aur uske subpackages default scanning
      mein cover honge.


=> Step 7: @Configuration Process Hota Hai

   -> Scanning ke through SpringConfiguration class milti hai.
   -> Spring us configuration class ko process karta hai.


=> Step 8: @Bean Methods Process Hote Hain

   Example:

   @Configuration
   public class SpringConfiguration {

       @Bean
       public Student studObj() {
           return new Student();
       }
   }

   -> Spring @Bean method ko identify karta hai.

   -> Method se returned Student object ko Bean ke roop
      mein register karta hai.


=> Step 9: Auto Configuration Apply Hoti Hai

   -> @EnableAutoConfiguration ke through Spring Boot available
      dependencies aur conditions ke according required
      configurations apply karta hai.


=> Step 10: ApplicationContext Refresh Hota Hai

   -> Bean definitions process hone ke baad ApplicationContext
      refresh hota hai.

   -> Required Beans create aur initialize hote hain.

   -> Dependency Injection bhi perform hota hai.


=> Step 11: ApplicationContext Return Hota Hai

   -> SpringApplication.run() ApplicationContext return karta hai.

   -> Hum us context ke through Beans access kar sakte hain.


   Example:

   ApplicationContext container =
       SpringApplication.run(MainApplication.class, args);

   Student s = container.getBean("studObj", Student.class);


=> Note:

   -> Ye steps conceptual flow samjhane ke liye hain.

   -> Actual internal implementation mein kuch operations
      ek-doosre ke saath overlap kar sakte hain.


=====================================================================

6. WHAT IF @SpringBootApplication IS NOT PRESENT?
=====================================================================

=> Agar hum @SpringBootApplication remove kar dete hain,
   toh Spring Boot automatically us annotation ke teeno
   behaviours enable nahi karega.

   Ab different cases samajhte hain:


-------------------------------------------------------------

CASE 1: NO CONFIGURATION ANNOTATION

-------------------------------------------------------------

   Example:

   public class MainApplication {

       public static void main(String[] args) {

           SpringApplication.run(MainApplication.class, args);
       }
   }


=> Working:

   -> MainApplication.class primary source ke roop mein pass hoti hai.

   -> Lekin is class par @SpringBootApplication ya koi
      configuration annotation nahi hai.

   -> Isliye is class se default component scanning aur
      auto-configuration enable nahi hogi.

   -> ApplicationContext create ho sakta hai, lekin required
      configuration aur Beans register na hone ki wajah se
      application expected tarike se kaam nahi karegi.


-------------------------------------------------------------

CASE 2: ONLY @Configuration PRESENT
-------------------------------------------------------------

   Example:

   @Configuration
   public class MainApplication {

       public static void main(String[] args) {

           SpringApplication.run(MainApplication.class, args);
       }

       @Bean
       public Student studObj() {
           return new Student();
       }
   }


=> Working:

   -> Spring @Configuration class ko process karega.

   -> Iske andar present @Bean method ko identify karega.

   -> Student object ko Bean ke roop mein register karega.

   -> Lekin sirf @Configuration se component scanning aur
      Spring Boot auto-configuration enable nahi hoti.


-------------------------------------------------------------

CASE 3: @Configuration + @ComponentScan

-------------------------------------------------------------

   Example:

   @Configuration
   @ComponentScan(basePackages = "com.p12.main")
   public class MainApplication {

       public static void main(String[] args) {

           SpringApplication.run(MainApplication.class, args);
       }
   }


=> Working:

   -> @Configuration configuration class ko identify karega.

   -> @ComponentScan specified package ko scan karega.

   -> Lekin @EnableAutoConfiguration present nahi hai,
      isliye Spring Boot auto-configuration enable nahi hogi.


-------------------------------------------------------------

CASE 4: THREE ANNOTATIONS SEPARATELY
-------------------------------------------------------------

   Example:

   @SpringBootConfiguration
   @EnableAutoConfiguration
   @ComponentScan
   public class MainApplication {

       public static void main(String[] args) {

           SpringApplication.run(MainApplication.class, args);
       }
   }


=> Working:

   -> @SpringBootConfiguration configuration class ko
      identify karega.

   -> @EnableAutoConfiguration auto-configuration enable karega.

   -> @ComponentScan component scanning enable karega.

   -> Ye teeno annotations milkar @SpringBootApplication
      ke basic combined behaviours provide karte hain.


=====================================================================

8. IS @SpringBootApplication COMPULSORY ON MAIN CLASS?
=====================================================================

=> Answer:

   NO, it is not compulsory to place @SpringBootApplication
   on the class containing the main() method.


=> Important Concept:

   -> main() method Java application ka entry point hota hai.

   -> @SpringBootApplication Spring Boot configuration
      annotation hai.

   -> Dono ka purpose alag-alag hai.

   -> Generally hum dono ko same class mein rakhte hain,
      lekin technically ye compulsory nahi hai.


=> Example: Annotation on Another Class


   Configuration Class:

   @SpringBootApplication
   public class MySpringConfiguration {
   }


   Main Class:

   public class MainApplication {

       public static void main(String[] args) {

           SpringApplication.run(MySpringConfiguration.class, args);
       }
   }


=> Working:

   -> main() method MainApplication class mein present hai.

   -> @SpringBootApplication MySpringConfiguration class
      par present hai.

   -> SpringApplication.run() mein hum MySpringConfiguration.class
      pass kar rahe hain.

   -> Isliye Spring Boot MySpringConfiguration ko primary
      source ke roop mein process karega.

   -> Default component scanning MySpringConfiguration ke
      package se start hogi.


=> Important Points:

   1. main() method kisi bhi suitable class mein ho sakta hai.

   2. @SpringBootApplication kisi suitable configuration
      class par lagaya ja sakta hai.

   3. SpringApplication.run() mein us configuration class
      ka reference pass karna hota hai jise primary source
      ke roop mein process karwana hai.

   4. Default component scanning ka base package annotated
      configuration class ke package par depend karta hai.

   5. Generally project ko simple aur understandable rakhne
      ke liye main() method aur @SpringBootApplication dono
      ek hi class mein rakhte hain.


=====================================================================

9. FINAL CONCLUSION

=====================================================================

   -> @SpringBootApplication Spring Boot application ke
      configuration-related behaviours enable karta hai.

   -> SpringApplication.run() application ko start karta hai.

   -> @Configuration configuration class define karta hai.

   -> @Bean method ke returned object ko Spring Container
      mein Bean ke roop mein register karta hai.

   -> @ComponentScan specified package aur uske subpackages
      scan karta hai.

   -> @EnableAutoConfiguration dependencies aur conditions
      ke according automatic configurations enable karta hai.

   -> main() method aur @SpringBootApplication ka same class
      mein hona compulsory nahi hai.

=====================================================================
*/

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.p12.main.beans.P2_StudentBeanClassForBeanCreatnUsgJavaConfigutn;

@SpringBootApplication
public class P2_SpringbootBeanCreatnPrgmUsgJavaConfigurationByFollowingSpringBootPackageStructreConventionApplicationMainApp {

	public static void main(String[] args) {
		ApplicationContext container = SpringApplication.run(
				P2_SpringbootBeanCreatnPrgmUsgJavaConfigurationByFollowingSpringBootPackageStructreConventionApplicationMainApp.class,
				args);
		
		
		P2_StudentBeanClassForBeanCreatnUsgJavaConfigutn std1 = (P2_StudentBeanClassForBeanCreatnUsgJavaConfigutn) container
				.getBean("studObj1");
		std1.display();
	}

}
