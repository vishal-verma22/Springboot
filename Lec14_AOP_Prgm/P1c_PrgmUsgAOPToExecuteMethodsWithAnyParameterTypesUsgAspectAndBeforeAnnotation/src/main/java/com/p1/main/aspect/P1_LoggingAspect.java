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
	// Single method ke liye Pointcut Expression define karte hai.

	// Agar ek se jyada methods ko match karna hai,
	// toh OR (||) operator ka use karte hai.
	// Dono mein se koi bhi method execute hone par @Before Advice execute hoga.

	// Single method
	//@Before("execution(* com.p1.main.service.P1_TransactionService.upiTransaction())")

	// Multiple methods using OR (||)
	//@Before("execution(* com.p1.main.service.P1_TransactionService.upiTransaction()) || execution(* com.p1.main.service.P1_TransactionService.internetBankingTransaction())")
	 
	
	// Executing all methods of a specific class
   // @Before("execution(* com.p1.main.service.P1_TransactionService.*())")
	
	
	//==> Executing specific methods of a class based on their parameter types.
	//==> upiTransaction() method will be matched only if it has an int parameter.
	//==> internetBankingTransaction() method will be matched only if it has a String parameter.
	//@Before("execution(* com.p1.main.service.P1_TransactionService.upiTransaction(int)) || execution(* com.p1.main.service.P1_TransactionService.internetBankingTransaction(String))")
	// Executing all methods of a specific class with any parameter type and any number of parameters.

	
	 // Executing all methods of a specific class with any parameter type and any number of parameters.
	@Before("execution(* com.p1.main.service.P1_TransactionService.*(..))")
	
	public void Logging() {
		
		System.out.println("----Logging code executed----");
	}
	
	

}
