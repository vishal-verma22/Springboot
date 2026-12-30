package com.p6.main.aspect;

import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

/*
 * Aspect class ka use cross-cutting concerns (jaise Logging, Security)
 * ko business logic se alag rakhne ke liye hota hai.
 *
 * @Aspect -> Spring ko batata hai ki ye class Aspect class hai.
 *
 * @Component -> Is class ka Bean Spring IoC Container me register karta hai.
 *
 * @Before -> Pointcut expression me specified method execute hone se
 *            pehle ye Advice method execute hota hai.
 *
 * @After -> Pointcut expression me specified method ka execution complete
 *           hone ke baad ye Advice method execute hota hai,
 *           chahe method normally complete ho ya exception throw kare.
 *
 */

@Aspect
@Component
@Order(2)
public class P6_LoggingAspect {

	// Syntax:
	// execution(return_type package_name.class_name.method_name(parameters))

	// Executing methods of multiple service classes
	// having String as their parameter type.
	//
	// First * -> Any return type.
	// Second * -> Any class name in the specified package.
	// Third * -> Any method name.
	// String -> Method must have exactly one String parameter.
	//
	// @Before Advice:
	// Matching target method execute hone se pehle LoggingBefore()
	// execute hoga.

	@Before("execution(* com.p6.main.service.*.*(String))")
	public void LoggingBefore() {

		System.out.println("----Logging code executed (Before method call)----");
	}

	// @After Advice:
	// Matching target method ka execution complete hone ke baad
	// LoggingAfter() execute hoga, chahe method normally complete ho
	// ya exception throw kare.

	@After("execution(* com.p6.main.service.*.*(String))")
	public void LoggingAfter() {

		System.out.println("----Logging code executed (After method call)----");
	}
}