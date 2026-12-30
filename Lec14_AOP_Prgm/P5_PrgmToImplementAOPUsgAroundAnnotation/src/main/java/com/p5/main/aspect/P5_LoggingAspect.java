package com.p5.main.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;
/*
 * Aspect class ka use common functionalities (jaise Logging, Security)
 * ko business logic se alag rakhne ke liye hota hai.
 *
 * @Aspect -> Spring ko batata hai ki ye class Aspect class hai.
 *
 * @Component -> Is class ka Bean Spring IoC Container me register karta hai.
 *
 * @Around -> Target method ke execute hone se pehle aur execute hone ke baad
 *            dono time Advice method ka code execute hota hai.
 *
 * ProceedingJoinPoint -> Target method ke execution ko control karne ke liye
 *                        use hota hai.
 *
 * proceed() -> Target method ko execute karta hai.
 *
 * Agar proceed() nahi likhenge, toh Target method execute nahi hoga.
 * Sirf proceed() se pehle wala code execute hoga.
 *
 */

@Aspect
@Component
public class P5_LoggingAspect {

    // Syntax:
    // execution(return_type package_name.class_name.method_name(parameters))

    // @Around Advice:
    // Target method execute hone se pehle aur baad mein
    // Logging code execute karne ke liye use hota hai.

    @Around("execution(* com.p5.main.service.P5_TransactionService.*())")
    public void Logging(ProceedingJoinPoint jointPoint) throws Throwable {

        // Target method execute hone se pehle
        System.out.println("----Logging code executed before----");

        // Target method ko execute karta hai.
        // proceed() -> Target method ko execute karta hai.

     // Agar proceed() nahi likhenge, toh target method execute nahi hoga.
     // Sirf @Around Advice ka proceed() se pehle wala code execute hoga.

        jointPoint.proceed();

        // Target method execute hone ke baad
        System.out.println("----Logging code executed After----");

    }

}