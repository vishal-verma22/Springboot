package com.p6.main.aspect;

import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

/*
 * Security Aspect class ka use security-related concerns
 * ko business logic se alag rakhne ke liye hota hai.
 *
 * @Aspect -> Spring ko batata hai ki ye class Aspect class hai.
 *
 * @Component -> Is class ka Bean Spring IoC Container me register karta hai.
 *
 * @Before -> Target method execute hone se pehle security check
 *            ka code execute hota hai.
 *
 * @After -> Target method ka execution complete hone ke baad
 *           security-related logging execute hoti hai.
 *
 */

@Aspect
@Component
@Order(1)

public class P6_SecurityAspect {

    // Matching service methods execute hone se pehle
    // security check ka code execute hoga.

    @Before("execution(* com.p6.main.service.*.*(String))")
    public void checkSecurityBefore() {

        System.out.println("----Security Check: Verifying  before User Access----");
    }

    // Matching service methods ka execution complete hone ke baad
    // security-related logging execute hogi.

    @After("execution(* com.p6.main.service.*.*(String))")
    public void checkSecurityAfter() {

        System.out.println("----Security Check: Verifying After User logout----");
    }

}
