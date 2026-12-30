package com.p5.main;
/*
 * PS:
 *
 * Spring Boot program to demonstrate AOP (Aspect-Oriented Programming)
 * using @Aspect and @Around annotations with ProceedingJoinPoint interface.
 *
 *
 *=========================================================
 
 * 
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

import com.p5.main.service.P5_TransactionService;

@SpringBootApplication

public class P5_PrgmToImplementAOPUsgAroundAnnotation_MainApp {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(P5_PrgmToImplementAOPUsgAroundAnnotation_MainApp.class,
				args);
		P5_TransactionService transaction = context.getBean(P5_TransactionService.class);
		transaction.upiTransaction();
		transaction.internetBankingTransaction();
		transaction.mobileBankingTransaction();;
	}

}
