package com.p1.main.aspect;
/*
Aspect class ka use cross-cutting concerns (jaise Logging, Security)
ko business logic se alag rakhne ke liye hota hai.

@Aspect -> Spring ko batata hai ki ye class Aspect class hai.

@Component -> Is class ka Bean Spring IoC Container me register karta hai.

@Before -> Jis method ko Pointcut expression me specify kiya hai,
		   us method ke execute hone se pehle ye Advice method execute hota hai.


*/
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class P1_LoggingAspect {
	//Syntax
			//execution(return_type Package name.class_name.method_name(parameters))
	
	// Executing all methods of a specific class whose first parameter
	// matches the specified type, followed by any number and any type
	// of remaining parameters.
	@Before("execution(* com.p1.main.service.P1_TransactionService.*(String,..))")
	
	public void Logging() {
		
		System.out.println("----Logging code executed----");
	}
	
	

}
