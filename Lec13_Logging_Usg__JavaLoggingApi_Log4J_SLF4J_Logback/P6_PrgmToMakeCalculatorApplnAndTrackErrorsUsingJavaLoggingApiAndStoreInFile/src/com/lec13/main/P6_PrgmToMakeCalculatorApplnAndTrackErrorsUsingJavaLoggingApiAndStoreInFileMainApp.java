package com.lec13.main;

/*
PS:
Program to create a Calculator Application to perform arithmetic operations,
 and track application errors using Java Logging APIand store
log messages in a file using Logger, FileHandler and SimpleFormatter.
*/

import java.io.IOException;
import java.util.Scanner;
import java.util.logging.FileHandler;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

public class P6_PrgmToMakeCalculatorApplnAndTrackErrorsUsingJavaLoggingApiAndStoreInFileMainApp {

	public static void main(String[] args) throws IOException {

		Logger logger = Logger.getLogger(
				P6_PrgmToMakeCalculatorApplnAndTrackErrorsUsingJavaLoggingApiAndStoreInFileMainApp.class.getName());
		FileHandler filehandler = new FileHandler(
				"D:\\SpringBoot\\Lec13_Logging_Usg__JavaLoggingApi_Log4J_SLF4J_Logback\\P6_PrgmToMakeCalculatorApplnAndTrackErrorsUsingJavaLoggingApiAndStoreInFile\\P6_logDetails.log",
				true);

		SimpleFormatter format = new SimpleFormatter();
		logger.addHandler(filehandler);

		filehandler.setFormatter(format);

		Scanner sc = new Scanner(System.in);
		String userChoose = "";
		int firstNum = 0;
		int secondNum = 0;

		do {

			try {
				System.out.println("Enter First Number:");

				firstNum = sc.nextInt();
				logger.log(Level.INFO, "First number: " + firstNum);
				System.out.println("Enter Second Number:");

				secondNum = sc.nextInt();
				logger.log(Level.INFO, "Second number: " + secondNum);

			} catch (Exception e) {
				System.out.println(e);
				logger.log(Level.SEVERE, e.toString());

				break;

			}

			System.out.println("Select Operator + ,-,/,:");

			String operator = sc.next();
			logger.log(Level.INFO, "Operator: " + operator);

			switch (operator) {

			case "+":
				int addition = firstNum + secondNum;

				System.out.println(addition);
				logger.log(Level.INFO, "Addition: " + addition);
				break;

			case "-":
				int substraction = firstNum - secondNum;

				System.out.println(substraction);
				logger.log(Level.INFO, "Substraction: " + substraction);

				break;

			case "*":
				int multiplication = firstNum * secondNum;

				System.out.println(multiplication);
				logger.log(Level.INFO, "Multiplication: " + multiplication);

				break;

			case "/":
				try {
					int division = firstNum / secondNum;

					System.out.println(division);
					logger.log(Level.INFO, "Division: " + division);
				} catch (Exception e) {
					logger.log(Level.SEVERE, e.toString());

				}
				break;

			default:
				System.out.println("Invalid opertor");
				logger.log(Level.WARNING, "Invalid operator: " + operator);

				break;

			}

			System.out.println("Do you want to  continue");
			userChoose = sc.next();
			logger.log(Level.INFO, "user Choose: " + userChoose);

		} while (!userChoose.equalsIgnoreCase("no"));

	}

}
