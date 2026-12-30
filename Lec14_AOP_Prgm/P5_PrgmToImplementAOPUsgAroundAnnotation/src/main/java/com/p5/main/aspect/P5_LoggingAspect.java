package com.p5.main.aspect;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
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
public class P5_LoggingAspect  {
	//Syntax
			//execution(return_type Package name.class_name.method_name(parameters))
	
	@Around("execution(* com.p5.main.service.P5_TransactionService.*())")
	  public void Logging(ProceedingJoinPoint jointPoint) throws Throwable {
		
		System.out.println("----Logging code executed before----");
		jointPoint.proceed();
		
		
		System.out.println("----Logging code executed After----");

	}
	
	

}
