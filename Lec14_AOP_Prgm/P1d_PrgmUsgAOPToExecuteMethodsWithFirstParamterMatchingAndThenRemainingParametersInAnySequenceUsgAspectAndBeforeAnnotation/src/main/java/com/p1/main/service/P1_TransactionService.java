package com.p1.main.service;

/*
 * @Service Annotation:
 *
 * 1. @Service -> Is annotation ka use Service Layer ki class ko identify karne ke liye hota hai.
 * 2. Spring Component Scanning ke through @Service annotated class ko detect karta hai.
   3@Service lagane se hume manually new keyword se object create karne ki zarurat nahi hoti.
 *    Spring khud Bean create karke manage karta hai.
 * 4. Spring us class ka object (Bean) create karke Spring IoC Container me register karta hai.
 * 5. Spring us Bean ka lifecycle manage karta hai.
 * 6. Hum Spring IoC Container se Bean ko getBean() ya Dependency Injection ke through access kar sakte hain.
 * 7. @Service internally @Component ka specialization hai.
 *    Matlab @Service ke upar @Component meta-annotation laga hota hai.
 * 8. Isliye @Service lagane par separately @Component lagane ki zarurat nahi hoti.
 * 9. @Service mainly Business Logic / Service Layer ki classes par use hota hai.
 
 * Important:
 * - Component Scanning enabled hona chahiye.
 * - Class scanned package ke andar honi chahiye.
 *
 * Example:
 * @Component  -> General-purpose Spring Bean.
 * @Service    -> Service Layer / Business Logic.
 * @Repository -> Database / DAO Layer.
 * @Controller -> Presentation / Web Layer.
 *
 * Note:
 * @Service is a specialization of @Component, so both can register
 * a class as a Spring Bean through Component Scanning.
 */

import org.springframework.stereotype.Service;

@Service
public class P1_TransactionService {

	public void upiTransaction(String name,int balance) {

		System.out.println("====Bussiness logic for  UPI transaction====");
	}

	public void internetBankingTransaction(String upId,double balance,boolean status) {  

		System.out.println("====Bussiness logic for  internet Banking  transaction====");
	}

	public void mobileBankingTransaction() {

		System.out.println("====Bussiness logic for  mobile Banking transaction====");
	}

}
