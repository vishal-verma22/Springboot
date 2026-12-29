package com.p1.main;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

import com.p1.main.service.P1_TransactionService;

@SpringBootApplication

public class P1_PrgmUsgAOPUsgAspectAndBeforeAnnotation_MainApp {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(P1_PrgmUsgAOPUsgAspectAndBeforeAnnotation_MainApp.class,
				args);
		P1_TransactionService transaction = context.getBean(P1_TransactionService.class);
		transaction.upiTransaction();
		transaction.internetBankingTransaction();
		transaction.mobileBankingTransaction();;
	}

}
