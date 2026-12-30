package com.p3.main;

import com.p3.main.aspect.P3_LoggingAspect;
/*
 * PS:
 * Develop a Spring Boot program to demonstrate
 * Aspect-Oriented Programming (AOP) using @Aspect,
 * @Before and @After annotations to execute logging
 * code before and after the execution of target methods
 * belonging to multiple service classes.
 *
 * To execute methods of multiple service classes:
 *
 * => Use * in place of the class name to match
 *    multiple service classes within a package.
 *
 * => Specify the required method parameter type
 *    to match only methods having that parameter type.
 *
 * Example:
 * @Before("execution(* com.p3.main.service.*.*(String))")
 *
 * @After("execution(* com.p3.main.service.*.*(String))")
 *
 * =========================================================
 
 * =========================================================
 
 * Create a Service class containing multiple transaction methods.
 * Create an Aspect class with a logging method that executes
 * before the upiTransaction() method using @Before annotation
 * and a pointcut expression.
 *
 * Finally, execute all service methods from the main application
 * and observe the output.
 * 
 * 
 * /*
 * AOP (Aspect-Oriented Programming):
 *
 * 1. AOP is a programming approach used to separate
 *    common or cross-cutting concerns from the main business logic.
 *
 * 2. Cross-cutting concerns are common functionalities
 *    that are required in multiple parts of an application.
 *
 * 3. Examples:
 *    - Logging
 *    - Security
 *    - Transaction Management
 *    - Exception Handling
 *    - Performance Monitoring
 *
 * 4. Why AOP?
 *    In OOP, we organize code using classes and objects.
 *    But sometimes common functionalities like Logging and Security
 *    are required in multiple classes or methods.
 *
 *    If we write the same code repeatedly in every method,
 *    it creates code duplication and makes maintenance difficult.
 *
 * 5. AOP solves this problem by separating common functionalities
 *    from the business logic and applying them wherever required.
 *
 * 6. AOP does not replace OOP.
 *    It works along with OOP to make applications more modular
 *    and maintainable.
 *
 * Example:
 * Without AOP:
 *    Logging code is written inside every business method.
 *
 * With AOP:
 *    Logging code is written separately in an Aspect class
 *    and executed automatically at the specified method.
 
 */
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

import com.p3.main.service.P3_OrderService;
import com.p3.main.service.P3_TransactionService;

@SpringBootApplication

public class P3_PrgmOfAOPToImplementAOPInMultipleClassMethodsUsgAfterAndBeforeAnnotation_Mainapp {

	private final P3_LoggingAspect p3_LoggingAspect;
	private final P3_TransactionService p3_TransactionService;

	P3_PrgmOfAOPToImplementAOPInMultipleClassMethodsUsgAfterAndBeforeAnnotation_Mainapp(
			P3_TransactionService p3_TransactionService, P3_LoggingAspect p3_LoggingAspect) {
		this.p3_TransactionService = p3_TransactionService;
		this.p3_LoggingAspect = p3_LoggingAspect;
	}

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication
				.run(P3_PrgmOfAOPToImplementAOPInMultipleClassMethodsUsgAfterAndBeforeAnnotation_Mainapp.class, args);
		P3_TransactionService transaction = context.getBean(P3_TransactionService.class);
		transaction.upiTransaction("vishal");
		System.out.println();

		transaction.internetBankingTransaction();
		System.out.println();

		transaction.mobileBankingTransaction();
		;

		System.out.println();
		P3_OrderService order = context.getBean(P3_OrderService.class);
		System.out.println();

		order.placeOrder("chicken");
		System.out.println();

		order.cancelOrder();
		System.out.println();

		order.updateOrder();
		System.out.println();

		order.trackOrder();
	}

}
