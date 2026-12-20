package com.p12.main;

import org.springframework.beans.factory.annotation.Autowired;
/*
PS:

    Develop a Spring Boot program to demonstrate Bean
    creation using @Component and @SpringBootApplication
    annotations, dependency injection using @Autowired,
    and calling the display() method after Bean initialization
    using @PostConstruct.
*/

/*
=====================================================================

=> WORKING OF @PostConstruct ANNOTATION

=====================================================================

-> Is program mein @PostConstruct annotation ka use call()
   method ko automatically execute karne ke liye kiya gaya hai.

-> Sabse pehle main() method execute hota hai.

-> SpringApplication.run() Spring Boot application ko start
   karta hai aur Spring Container create karta hai.

-> @SpringBootApplication ke through component scanning hoti hai.

-> Spring ko @Component("studObj1") annotation wali
   StudentBean class milti hai.

-> Spring StudentBean class ka object create karke
   Spring Container mein Bean ke roop mein register karta hai.

-> @Value annotation ke through StudentBean ke variables
   initialize hote hain.

-> @Autowired annotation ke through StudentBean ka Bean
   stud1 variable mein inject hota hai.

-> Jab Bean initialization aur dependency injection complete
   ho jaata hai, tab @PostConstruct annotation wala call()
   method automatically execute hota hai.

-> call() method ke andar stud1.display() method call hota hai.

-> display() method student ki details console par print karta hai.

=> IMPORTANT:

-> @PostConstruct directly display() method ko execute nahi karta.

-> Ye call() method ko automatically execute karta hai.

-> call() method ke andar humne display() method ko call kiya hai.

=====================================================================
*/
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.p12.main.beans.P4_StudentBeanClassForBeanCreatnUsgComponentAnnotn;

import jakarta.annotation.PostConstruct;

@SpringBootApplication
public class P4_SpringBootPrgrmToCreateBeanUsgComponentAndSpringBootAnnotnPostConstructAnntnUsgDefaultPackageApplicationMainApp {
	
	@Autowired
	P4_StudentBeanClassForBeanCreatnUsgComponentAnnotn stud1;

	public static void main(String[] args) {
		
		
	SpringApplication.run(P4_SpringBootPrgrmToCreateBeanUsgComponentAndSpringBootAnnotnPostConstructAnntnUsgDefaultPackageApplicationMainApp.class, args);
	
	
	
	}
	@PostConstruct
	public void call() {
		stud1.display();
		
	}

}
