package com.p22.main;

/*
 * PS:
 * To understand how to modify the default logging configuration
 * of Spring Boot using a Logback XML configuration file and
 * customize logging levels, console appenders and log message patterns.
 
 * Important Notes:
 *
 * 1. Logback XML configuration file ke default names:
 *    - logback.xml
 *    - logback-spring.xml
 *
 * 2. Dono file names Spring Boot mein supported hain.
 *
 * 3. Agar hum myconfig.xml jaisa custom name rakhte hain,
 *    toh Spring Boot automatically load nahi karega.
 *    Custom name ke liye application.properties file mein
 *    logging.config=classpath:myconfig.xml specify karna hoga.
 *
 * 4. XML configuration file ko src/main/resources folder
 *    mein rakhna recommended hai, taaki classpath par available rahe.
 *    src
 		└── main
     	     └── resources
         		   └── logback-spring.xml

 * 7. Configuration file load karne ke liye koi separate method
 *    ya manual Java code likhne ki zarurat nahi hoti.
 *    Spring Boot automatically supported configuration load karta hai.
 *
 *
 */
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class P22_ModifyingDefaultLoggingOfSpringBootUsgXmlFileMainApp {

	public static void main(String[] args) {
		SpringApplication.run(P22_ModifyingDefaultLoggingOfSpringBootUsgXmlFileMainApp.class, args);
	}

}
