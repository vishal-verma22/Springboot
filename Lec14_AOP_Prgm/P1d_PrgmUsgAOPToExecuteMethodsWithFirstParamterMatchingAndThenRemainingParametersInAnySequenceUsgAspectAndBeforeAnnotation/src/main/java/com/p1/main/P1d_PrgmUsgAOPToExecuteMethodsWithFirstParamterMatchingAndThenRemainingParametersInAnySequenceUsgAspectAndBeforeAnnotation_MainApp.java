package com.p1.main;
/*
 * PS:
 * Develop a Spring Boot program to demonstrate
 * Aspect-Oriented Programming (AOP) using @Aspect
 * and @Before annotations to execute logging code
 * before methods of a specific service class whose
 * first parameter matches a specified type, followed
 * by any number and any type of remaining parameters.
 *
 * To execute methods with a matching first parameter:
 *
 * => Use star (*) in place of the method name.
 * => Specify the required first parameter type.
 * => Use (..) after the first parameter type to match
 *    any number and any type of remaining parameters.
 *
 * Example:
 * @Before("execution(* com.p1.main.service.P1_TransactionService.*(String,..))")
 
 =========================================================
 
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

import com.p1.main.service.P1_TransactionService;

@SpringBootApplication

public class P1d_PrgmUsgAOPToExecuteMethodsWithFirstParamterMatchingAndThenRemainingParametersInAnySequenceUsgAspectAndBeforeAnnotation_MainApp {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication
				.run(P1d_PrgmUsgAOPToExecuteMethodsWithFirstParamterMatchingAndThenRemainingParametersInAnySequenceUsgAspectAndBeforeAnnotation_MainApp.class, args);
		P1_TransactionService transaction = context.getBean(P1_TransactionService.class);
		transaction.upiTransaction("sanika",200);
		transaction.internetBankingTransaction("vishal24",50.0,true);
		transaction.mobileBankingTransaction();
		;
	}

}
