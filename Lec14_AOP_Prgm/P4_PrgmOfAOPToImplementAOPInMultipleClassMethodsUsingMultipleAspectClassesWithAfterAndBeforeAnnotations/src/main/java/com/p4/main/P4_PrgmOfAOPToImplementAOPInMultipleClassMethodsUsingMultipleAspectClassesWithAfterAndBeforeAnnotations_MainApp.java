package com.p4.main;

import com.p4.main.service.P4_OrderService;
import com.p4.main.service.P4_TransactionService;

/*/*
 * PS:
 * Develop a Spring Boot program to demonstrate
 * AOP using multiple Aspect classes with @Aspect,
 * @Before and @After annotations.
 *
 * Create separate Aspect classes for Logging and Security.
 *
 * Execute Logging and Security code before and after
 * the execution of matching methods in multiple service classes.
 *
 * Use Pointcut Expression to specify which methods
 * should execute the Advice methods.
 *
 * Example:
 * P4_LoggingAspect
 * P4_SecurityAspect
 *
 
 * =========================================================
 
 * =========================================================
 /*
 * Create multiple Service classes containing different methods.
 *
 * Create separate Aspect classes for Logging and Security.
 *
 * Use @Before and @After annotations with Pointcut Expressions
 * to execute Logging and Security code before and after
 * the execution of matching service methods.
 *
 * Finally, execute all service methods from the main application
 * and observe the output.
 *
 */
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
@SpringBootApplication

public class P4_PrgmOfAOPToImplementAOPInMultipleClassMethodsUsingMultipleAspectClassesWithAfterAndBeforeAnnotations_MainApp {


	public static void main(String[] args) {
		ApplicationContext context = SpringApplication
				.run(P4_PrgmOfAOPToImplementAOPInMultipleClassMethodsUsingMultipleAspectClassesWithAfterAndBeforeAnnotations_MainApp.class, args);
		P4_TransactionService transaction = context.getBean(P4_TransactionService.class);
		transaction.upiTransaction("vishal");
		System.out.println();

		transaction.internetBankingTransaction();
		System.out.println();

		transaction.mobileBankingTransaction();
		;

		System.out.println();
		P4_OrderService order = context.getBean(P4_OrderService.class);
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
